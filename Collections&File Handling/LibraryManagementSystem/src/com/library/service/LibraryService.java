package com.library.service;

import com.library.model.*;
import com.library.users.*;
import com.library.transactions.*;
import java.util.*;
import java.text.SimpleDateFormat;
import java.util.concurrent.TimeUnit;

public class LibraryService {
    private Library library;
    private HashMap<String, Member> membersMap = new HashMap<>();
    private List<String> transactions = new ArrayList<>();
    private HashMap<String, List<Integer>> ratings = new HashMap<>();
    private HashMap<String, List<String>> memberActivities = new HashMap<>();
    private HashMap<String, Date> bookDueDates = new HashMap<>();
    private HashMap<String, String> bookReservations = new HashMap<>();
    private boolean dashboardShown = false;
    
    public LibraryService(Library library) {
        this.library = library;
    }
    
    public void addMember(Member m) {
        membersMap.put(m.getId(), m);
        addActivity(m.getId(), "Member registered with type: " + m.getMembershipType());
    }
    
    public Member findMember(String id) {
        return membersMap.get(id);
    }
    
    private void addActivity(String memberId, String activity) {
        memberActivities.putIfAbsent(memberId, new ArrayList<>());
        memberActivities.get(memberId).add(new Date() + " - " + activity);
    }
    
    public void showMemberActivities(String memberId) {
        List<String> activities = memberActivities.get(memberId);
        System.out.println("\n=== MEMBER ACTIVITY LOG ===");
        if (activities == null || activities.isEmpty()) {
            System.out.println("No activities recorded.");
        } else {
            for (String activity : activities) {
                System.out.println(activity);
            }
        }
    }
    
    public void resetDashboardFlag() {
        dashboardShown = false;
    }
    
    public void showMemberDashboard(Member member, boolean forceShow) {
        if (!forceShow && dashboardShown) {
            return;
        }
        
        System.out.println("\n========== REAL-TIME MEMBER DASHBOARD ==========");
        System.out.println("Member: " + member.getName());
        System.out.println("Member ID: " + member.getId());
        System.out.println("Membership: " + member.getMembershipType());
        System.out.println("--------------------------------------------------");
        System.out.println("CURRENT BORROWING STATUS");
        System.out.println("   Books Borrowed: " + member.getBorrowedBooks() + "/" + member.getMaxBorrowLimit());
        System.out.println("   Available Slots: " + (member.getMaxBorrowLimit() - member.getBorrowedBooks()));
        System.out.println("--------------------------------------------------");
        System.out.println("FINE STATUS");
        System.out.println("   Total Pending Fine: ₹" + member.getTotalFines());
        System.out.println("--------------------------------------------------");
        System.out.println("OVERDUE BOOKS ALERT");
        
        boolean hasOverdue = false;
        Date currentDate = new Date();
        for (Map.Entry<String, Date> entry : member.getBorrowedBooksWithDueDate().entrySet()) {
            if (currentDate.after(entry.getValue())) {
                long diff = currentDate.getTime() - entry.getValue().getTime();
                long daysOverdue = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
                System.out.println("   WARNING: Book " + entry.getKey() + " is " + daysOverdue + " days overdue!");
                hasOverdue = true;
            }
        }
        if (!hasOverdue) {
            System.out.println("   No overdue books!");
        }
        System.out.println("==================================================\n");
        
        dashboardShown = true;
    }
    
    public boolean issueBookWithDueDate(String memberId, String bookId, int daysToReturn) {
        Member member = membersMap.get(memberId);
        Book book = library.findBook(bookId);
        
        if (member == null) {
            System.out.println("Member not found!");
            return false;
        }
        
        if (book == null) {
            System.out.println("Book not found!");
            return false;
        }
        
        if (!book.isAvailable()) {
            System.out.println("Book is not available!");
            return false;
        }
        
        if (!member.canBorrow()) {
            System.out.println("Borrowing limit reached! Max limit: " + member.getMaxBorrowLimit());
            return false;
        }
        
        if (member.getTotalFines() > 0) {
            System.out.println("Please clear pending fines of ₹" + member.getTotalFines() + " before issuing new books!");
            return false;
        }
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, daysToReturn);
        Date dueDate = cal.getTime();
        
        book.setAvailable(false);
        member.incrementBorrow();
        member.addBorrowedBook(bookId, dueDate);
        bookDueDates.put(bookId, dueDate);
        book.incrementBorrowCount();
        
        String issueRecord = "Issued: " + book.getTitle() + " (ID: " + bookId + ") on " + new Date() + " | Due: " + dueDate;
        member.addToBorrowingHistory(issueRecord);
        addActivity(memberId, issueRecord);
        
        transactions.add(member.getName() + " | ISSUE | " + bookId + " | Due Date: " + dueDate);
        
        System.out.println("Book issued successfully!");
        System.out.println("Due Date: " + dueDate);
        System.out.println("Late fine: ₹5 per day after due date");
        return true;
    }
    
    public double returnBookWithFine(String memberId, String bookId, int actualReturnDays) {
        Member member = membersMap.get(memberId);
        Book book = library.findBook(bookId);
        
        if (member == null || book == null) {
            System.out.println("Invalid return request!");
            return 0;
        }
        
        Date dueDate = member.getBorrowedBooksWithDueDate().get(bookId);
        if (dueDate == null) {
            System.out.println("Book not borrowed by this member!");
            return 0;
        }
        
        FineStrategy fs = new FineStrategy();
        int fine = fs.calculateFine(actualReturnDays);
        
        if (fine > 0) {
            member.addFine(fine);
            System.out.println("Late return! Fine charged: ₹" + fine);
        } else {
            System.out.println("Book returned on time!");
        }
        
        book.setAvailable(true);
        member.decrementBorrow();
        member.removeBorrowedBook(bookId);
        
        String returnRecord = "Returned: " + book.getTitle() + " (ID: " + bookId + ") on " + new Date() + " | Fine: ₹" + fine;
        member.addToBorrowingHistory(returnRecord);
        addActivity(memberId, returnRecord);
        
        transactions.add(member.getName() + " | RETURN | " + bookId + " | Fine: ₹" + fine);
        
        return fine;
    }
    
    public boolean reserveBook(String memberId, String bookId) {
        Member member = membersMap.get(memberId);
        Book book = library.findBook(bookId);
        
        if (member == null || book == null) {
            System.out.println("Invalid reservation request!");
            return false;
        }
        
        if (book.isAvailable()) {
            System.out.println("Book is available! You can issue it directly.");
            return false;
        }
        
        if (bookReservations.containsKey(bookId)) {
            System.out.println("Book is already reserved by another member!");
            return false;
        }
        
        bookReservations.put(bookId, memberId);
        addActivity(memberId, "Reserved book: " + book.getTitle() + " (ID: " + bookId + ")");
        System.out.println("Book reserved successfully! You'll be notified when available.");
        return true;
    }
    
    public void showPopularBooks() {
        System.out.println("\n========== MOST POPULAR BOOKS (Real-time) ==========");
        
        List<Book> books = library.getBooks();
        if (books.isEmpty()) {
            System.out.println("No books in library!");
            return;
        }
        
        books.sort((b1, b2) -> Integer.compare(b2.getBorrowCount(), b1.getBorrowCount()));
        
        System.out.println("--------------------------------------------------");
        System.out.println("Rank | Book Title                           | Times Borrowed");
        System.out.println("--------------------------------------------------");
        
        int rank = 1;
        for (int i = 0; i < Math.min(5, books.size()); i++) {
            Book b = books.get(i);
            System.out.printf("  %d   | %-36s |      %d\n", 
                rank++, 
                b.getTitle().length() > 36 ? b.getTitle().substring(0, 33) + "..." : b.getTitle(),
                b.getBorrowCount());
        }
        System.out.println("==================================================\n");
    }
    
    public void showTopBorrowers() {
        System.out.println("\n========== TOP BORROWERS LEADERBOARD ==========");
        
        if (membersMap.isEmpty()) {
            System.out.println("No members registered!");
            return;
        }
        
        List<Map.Entry<String, Member>> memberList = new ArrayList<>(membersMap.entrySet());
        memberList.sort((m1, m2) -> Integer.compare(m2.getValue().getBorrowedBooks(), m1.getValue().getBorrowedBooks()));
        
        System.out.println("--------------------------------------------------");
        System.out.println("Rank | Member Name                           | Books Issued");
        System.out.println("--------------------------------------------------");
        
        int rank = 1;
        for (int i = 0; i < Math.min(5, memberList.size()); i++) {
            Member m = memberList.get(i).getValue();
            System.out.printf("  %d   | %-36s |      %d\n", 
                rank++, 
                m.getName().length() > 36 ? m.getName().substring(0, 33) + "..." : m.getName(),
                m.getBorrowedBooks());
        }
        System.out.println("==================================================\n");
    }
    
    public void recommendBooks(String memberId) {
        Member member = membersMap.get(memberId);
        if (member == null) return;
        
        System.out.println("\n========== PERSONALIZED RECOMMENDATIONS ==========");
        
        System.out.println("Recommended for you based on library trends:");
        int count = 0;
        for (Book book : library.getBooks()) {
            if (book.isAvailable() && count < 3) {
                System.out.println("   * " + book.getTitle() + " (" + book.getCategory() + ")");
                count++;
            }
        }
        if (count == 0) {
            System.out.println("   No recommendations available at the moment.");
        }
        System.out.println("==================================================\n");
    }
    
    public void showOverdueBooksReport() {
        System.out.println("\n========== OVERDUE BOOKS REPORT ==========");
        
        Date currentDate = new Date();
        boolean hasOverdue = false;
        
        System.out.println("--------------------------------------------------");
        for (Member member : membersMap.values()) {
            for (Map.Entry<String, Date> entry : member.getBorrowedBooksWithDueDate().entrySet()) {
                if (currentDate.after(entry.getValue())) {
                    long diff = currentDate.getTime() - entry.getValue().getTime();
                    long daysOverdue = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
                    long fine = daysOverdue * 5;
                    Book book = library.findBook(entry.getKey());
                    String bookTitle = (book != null) ? book.getTitle() : "Unknown";
                    
                    System.out.println("Member: " + member.getName() + " | Book: " + bookTitle + " | Days: " + daysOverdue + " | Fine: ₹" + fine);
                    hasOverdue = true;
                }
            }
        }
        
        if (!hasOverdue) {
            System.out.println("No overdue books!");
        }
        System.out.println("==========================================\n");
    }
    
    public void showRevenueReport() {
        System.out.println("\n========== REVENUE REPORT ==========");
        
        double totalFines = 0;
        for (Member member : membersMap.values()) {
            totalFines += member.getTotalFines();
        }
        
        System.out.println("Financial Summary:");
        System.out.println("   * Total Fines Collected: ₹" + totalFines);
        System.out.println("   * Active Members: " + membersMap.size());
        System.out.println("   * Total Books in Library: " + library.getBooks().size());
        System.out.println("   * Total Books Borrowed: " + getTotalBorrowedBooks());
        System.out.println("====================================\n");
    }
    
    private int getTotalBorrowedBooks() {
        int total = 0;
        for (Member member : membersMap.values()) {
            total += member.getBorrowedBooks();
        }
        return total;
    }
    
    public void addRating(String bookId, int rating) {
        ratings.putIfAbsent(bookId, new ArrayList<>());
        ratings.get(bookId).add(rating);
        System.out.println("Rating submitted successfully!");
    }
    
    public void showTopRated() {
        System.out.println("\n========== TOP RATED BOOKS ==========");
        
        if (ratings.isEmpty()) {
            System.out.println("No ratings available yet!");
            return;
        }
        
        System.out.println("--------------------------------------------------");
        List<Map.Entry<String, Double>> ratingList = new ArrayList<>();
        for (String bid : ratings.keySet()) {
            List<Integer> list = ratings.get(bid);
            double avg = list.stream().mapToInt(i -> i).average().orElse(0);
            ratingList.add(new AbstractMap.SimpleEntry<>(bid, avg));
        }
        
        ratingList.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
        
        for (int i = 0; i < Math.min(5, ratingList.size()); i++) {
            Map.Entry<String, Double> entry = ratingList.get(i);
            Book book = library.findBook(entry.getKey());
            if (book != null) {
                System.out.printf("%-35s Rating: %.1f/5.0\n", 
                    book.getTitle().length() > 35 ? book.getTitle().substring(0, 32) + "..." : book.getTitle(),
                    entry.getValue());
            }
        }
        System.out.println("======================================\n");
    }
    
    public void showTransactions() {
        System.out.println("\n========== TRANSACTION HISTORY ==========");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found!");
        } else {
            System.out.println("--------------------------------------------------");
            for (String t : transactions) {
                System.out.println(t);
            }
        }
        System.out.println("============================================\n");
    }
    
    public void showMostBorrowed() {
        showPopularBooks();
    }
    
    public void saveDataToFile() {
        try {
            java.io.FileWriter fw = new java.io.FileWriter("library_data.txt");
            fw.write("===== LIBRARY MANAGEMENT SYSTEM DATA =====\n");
            fw.write("Generated on: " + new Date() + "\n\n");
            
            fw.write("===== TRANSACTION DATA =====\n");
            for (String t : transactions) {
                fw.write(t + "\n");
            }
            
            fw.write("\n===== MEMBER DATA =====\n");
            for (Member m : membersMap.values()) {
                fw.write("ID: " + m.getId() + ", Name: " + m.getName() + 
                        ", Type: " + m.getMembershipType() + 
                        ", Books Borrowed: " + m.getBorrowedBooks() +
                        ", Total Fines: ₹" + m.getTotalFines() + "\n");
            }
            
            fw.write("\n===== RATINGS DATA =====\n");
            for (String bid : ratings.keySet()) {
                List<Integer> list = ratings.get(bid);
                double avg = list.stream().mapToInt(i -> i).average().orElse(0);
                fw.write("Book ID: " + bid + ", Average Rating: " + avg + "\n");
            }
            
            fw.close();
            System.out.println("Data Saved Successfully!");
        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }
}