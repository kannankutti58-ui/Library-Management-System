package com.library.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String transactionId;
    private String memberId;
    private String memberName;
    private String bookId;
    private String bookTitle;
    private String transactionType;
    private LocalDateTime transactionDate;
    private double fineAmount;
    private LocalDateTime dueDate;
    private int daysLate;
    private String status;
    
    // NEW fields for payment
    private double bookPrice;
    private double totalAmount;
    private String paymentMethod;  // CASH, GPAY, CARD, UPI
    private String paymentStatus;   // PAID, PENDING, FAILED
    
    public Transaction() {}
    
    // Getters
    public Long getId() { return id; }
    public String getTransactionId() { return transactionId; }
    public String getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public String getBookId() { return bookId; }
    public String getBookTitle() { return bookTitle; }
    public String getTransactionType() { return transactionType; }
    public LocalDateTime getTransactionDate() { return transactionDate; }
    public double getFineAmount() { return fineAmount; }
    public LocalDateTime getDueDate() { return dueDate; }
    public int getDaysLate() { return daysLate; }
    public String getStatus() { return status; }
    public double getBookPrice() { return bookPrice; }
    public double getTotalAmount() { return totalAmount; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
    
    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public void setBookId(String bookId) { this.bookId = bookId; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
    public void setTransactionDate(LocalDateTime transactionDate) { this.transactionDate = transactionDate; }
    public void setFineAmount(double fineAmount) { this.fineAmount = fineAmount; }
    public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }
    public void setDaysLate(int daysLate) { this.daysLate = daysLate; }
    public void setStatus(String status) { this.status = status; }
    public void setBookPrice(double bookPrice) { this.bookPrice = bookPrice; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
}