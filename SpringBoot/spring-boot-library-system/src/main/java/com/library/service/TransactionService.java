package com.library.service;

import com.library.dto.ApiResponse;
import com.library.dto.IssueRequestDTO;
import com.library.dto.ReturnRequestDTO;
import com.library.entity.Book;
import com.library.entity.Member;
import com.library.entity.Transaction;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransactionService {
    
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Transactional
    public ApiResponse<Transaction> issueBook(IssueRequestDTO request) {
        Optional<Member> memberOpt = memberRepository.findByMemberId(request.getMemberId());
        if (memberOpt.isEmpty()) {
            return ApiResponse.error("Member not found", "MEMBER_NOT_FOUND");
        }
        Member member = memberOpt.get();
        
        Optional<Book> bookOpt = bookRepository.findByBookId(request.getBookId());
        if (bookOpt.isEmpty()) {
            return ApiResponse.error("Book not found", "BOOK_NOT_FOUND");
        }
        Book book = bookOpt.get();
        
        if (!book.isAvailable()) {
            return ApiResponse.error("Book is not available", "BOOK_UNAVAILABLE");
        }
        
        if (member.getBorrowedBooksCount() >= member.getMaxBorrowLimit()) {
            return ApiResponse.error("Borrowing limit reached", "LIMIT_REACHED");
        }
        
        if (member.getTotalFines() > 0) {
            return ApiResponse.error("Please clear pending fines of ₹" + member.getTotalFines(), "PENDING_FINES");
        }
        
        book.setAvailable(false);
        member.setBorrowedBooksCount(member.getBorrowedBooksCount() + 1);
        book.setBorrowCount(book.getBorrowCount() + 1);
        
        LocalDateTime dueDate = LocalDateTime.now().plusDays(request.getDaysToReturn());
        
        Transaction transaction = new Transaction();
        transaction.setTransactionId("TXN" + UUID.randomUUID().toString().substring(0, 8));
        transaction.setMemberId(member.getMemberId());
        transaction.setMemberName(member.getName());
        transaction.setBookId(book.getBookId());
        transaction.setBookTitle(book.getTitle());
        transaction.setTransactionType("ISSUE");
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setDueDate(dueDate);
        transaction.setStatus("SUCCESS");
        transaction.setFineAmount(0);
        transaction.setBookPrice(book.getPrice());
        transaction.setTotalAmount(0);
        transaction.setPaymentMethod(null);
        transaction.setPaymentStatus("NOT_REQUIRED");
        
        member.getBorrowingHistory().add("📖 Issued: " + book.getTitle() + " (ID: " + book.getBookId() + ") on " + LocalDateTime.now());
        
        bookRepository.save(book);
        memberRepository.save(member);
        Transaction savedTransaction = transactionRepository.save(transaction);
        
        return ApiResponse.success(savedTransaction, "✅ Book issued successfully!\n📚 Book: " + book.getTitle() + "\n💰 Price: ₹" + book.getPrice() + "\n📅 Due Date: " + dueDate);
    }
    
    @Transactional
    public ApiResponse<Transaction> returnBook(ReturnRequestDTO request) {
        Optional<Member> memberOpt = memberRepository.findByMemberId(request.getMemberId());
        if (memberOpt.isEmpty()) {
            return ApiResponse.error("Member not found", "MEMBER_NOT_FOUND");
        }
        Member member = memberOpt.get();
        
        Optional<Book> bookOpt = bookRepository.findByBookId(request.getBookId());
        if (bookOpt.isEmpty()) {
            return ApiResponse.error("Book not found", "BOOK_NOT_FOUND");
        }
        Book book = bookOpt.get();
        
        // Calculate fine (₹5 per day after 15 days)
        int fine = 0;
        String fineMessage = "";
        if (request.getDaysLate() > 15) {
            fine = (request.getDaysLate() - 15) * 5;
            member.setTotalFines(member.getTotalFines() + fine);
            fineMessage = "⚠️ Late return! Fine charged: ₹" + fine;
        } else if (request.getDaysLate() > 0) {
            fineMessage = "✅ Book returned on time! No fine.";
        } else {
            fineMessage = "✅ Book returned on time!";
        }
        
        book.setAvailable(true);
        member.setBorrowedBooksCount(member.getBorrowedBooksCount() - 1);
        
        Transaction transaction = new Transaction();
        transaction.setTransactionId("TXN" + UUID.randomUUID().toString().substring(0, 8));
        transaction.setMemberId(member.getMemberId());
        transaction.setMemberName(member.getName());
        transaction.setBookId(book.getBookId());
        transaction.setBookTitle(book.getTitle());
        transaction.setTransactionType("RETURN");
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setFineAmount(fine);
        transaction.setDaysLate(request.getDaysLate());
        transaction.setStatus("SUCCESS");
        transaction.setBookPrice(book.getPrice());
        transaction.setTotalAmount(fine);
        transaction.setPaymentMethod(request.getPaymentMethod());
        transaction.setPaymentStatus(fine > 0 ? "PENDING" : "COMPLETED");
        
        member.getBorrowingHistory().add("📚 Returned: " + book.getTitle() + " (ID: " + book.getBookId() + ") on " + LocalDateTime.now() + " | Fine: ₹" + fine);
        
        bookRepository.save(book);
        memberRepository.save(member);
        Transaction savedTransaction = transactionRepository.save(transaction);
        
        String message = "✅ Book returned successfully!\n📚 Book: " + book.getTitle() + "\n" + fineMessage;
        if (fine > 0) {
            message += "\n💰 Total Fine to Pay: ₹" + fine + "\n💳 Please pay using Payment Method";
        }
        
        return ApiResponse.success(savedTransaction, message);
    }
    
    @Transactional
    public ApiResponse<Transaction> payFine(String memberId, double amount, String paymentMethod) {
        Optional<Member> memberOpt = memberRepository.findByMemberId(memberId);
        if (memberOpt.isEmpty()) {
            return ApiResponse.error("Member not found", "MEMBER_NOT_FOUND");
        }
        Member member = memberOpt.get();
        
        if (member.getTotalFines() <= 0) {
            return ApiResponse.error("No pending fines to pay", "NO_FINES");
        }
        
        if (amount > member.getTotalFines()) {
            return ApiResponse.error("Amount exceeds pending fines", "INVALID_AMOUNT");
        }
        
        double remainingFine = member.getTotalFines() - amount;
        member.setTotalFines(remainingFine);
        
        Transaction transaction = new Transaction();
        transaction.setTransactionId("PAY" + UUID.randomUUID().toString().substring(0, 8));
        transaction.setMemberId(member.getMemberId());
        transaction.setMemberName(member.getName());
        transaction.setTransactionType("PAYMENT");
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setFineAmount(amount);
        transaction.setTotalAmount(amount);
        transaction.setPaymentMethod(paymentMethod);
        transaction.setPaymentStatus("COMPLETED");
        transaction.setStatus("SUCCESS");
        
        member.getBorrowingHistory().add("💰 Paid: ₹" + amount + " via " + paymentMethod + " on " + LocalDateTime.now());
        
        memberRepository.save(member);
        Transaction savedTransaction = transactionRepository.save(transaction);
        
        return ApiResponse.success(savedTransaction, "✅ Payment successful!\n💰 Amount Paid: ₹" + amount + "\n💳 Method: " + paymentMethod + "\n📉 Remaining Fine: ₹" + remainingFine);
    }
    
    public ApiResponse<List<Transaction>> getMemberTransactions(String memberId) {
        return ApiResponse.success(transactionRepository.findByMemberId(memberId), "Transaction history");
    }
    
    public ApiResponse<Double> getTotalFineCollected() {
        Double totalFine = transactionRepository.getTotalFineCollected();
        return ApiResponse.success(totalFine != null ? totalFine : 0.0, "Total fine collected");
    }
    
    public ApiResponse<List<Transaction>> getAllTransactions() {
        return ApiResponse.success(transactionRepository.findAll(), "All transactions");
    }
}