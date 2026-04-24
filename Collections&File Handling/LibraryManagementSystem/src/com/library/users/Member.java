package com.library.users;

import java.util.*;

public class Member extends Person {
    private String membershipType;
    private int borrowedBooks;
    private List<String> borrowingHistory;
    private Map<String, Date> borrowedBooksWithDueDate;
    private double totalFines;
    private List<String> paymentHistory;
    private int maxBorrowLimit;
    
    public Member(String id, String name, String type) {
        super(id, name);
        this.membershipType = type;
        this.borrowedBooks = 0;
        this.borrowingHistory = new ArrayList<>();
        this.borrowedBooksWithDueDate = new HashMap<>();
        this.totalFines = 0;
        this.paymentHistory = new ArrayList<>();
        this.maxBorrowLimit = type.equals("PREMIUM") ? 10 : 5;
    }
    
    @Override
    public void showRole() {
        System.out.println("Role: Member | Type: " + membershipType);
    }
    
    public void incrementBorrow() { 
        borrowedBooks++; 
    }
    
    public void decrementBorrow() { 
        borrowedBooks--; 
    }
    
    public int getBorrowedBooks() { 
        return borrowedBooks; 
    }
    
    public String getMembershipType() {
        return membershipType;
    }
    
    public int getMaxBorrowLimit() {
        return maxBorrowLimit;
    }
    
    public void addToBorrowingHistory(String record) {
        borrowingHistory.add(record);
    }
    
    public void showBorrowingHistory() {
        System.out.println("\n========== BORROWING HISTORY ==========");
        if (borrowingHistory.isEmpty()) {
            System.out.println("No borrowing history found.");
        } else {
            for (String record : borrowingHistory) {
                System.out.println(record);
            }
        }
        System.out.println("=========================================");
    }
    
    public void addBorrowedBook(String bookId, Date dueDate) {
        borrowedBooksWithDueDate.put(bookId, dueDate);
    }
    
    public void removeBorrowedBook(String bookId) {
        borrowedBooksWithDueDate.remove(bookId);
    }
    
    public Map<String, Date> getBorrowedBooksWithDueDate() {
        return borrowedBooksWithDueDate;
    }
    
    public void addFine(double fine) {
        totalFines += fine;
    }
    
    public double getTotalFines() {
        return totalFines;
    }
    
    public void payFine(double amount, String method) {
        if (amount <= totalFines) {
            totalFines -= amount;
            String paymentRecord = "Paid: ₹" + amount + " via " + method + " on " + new Date();
            paymentHistory.add(paymentRecord);
            System.out.println("Payment successful! Remaining fine: ₹" + totalFines);
        } else {
            System.out.println("Invalid payment amount!");
        }
    }
    
    public void showPaymentHistory() {
        System.out.println("\n========== PAYMENT HISTORY ==========");
        if (paymentHistory.isEmpty()) {
            System.out.println("No payment history found.");
        } else {
            for (String payment : paymentHistory) {
                System.out.println(payment);
            }
        }
        System.out.println("=====================================");
    }
    
    public boolean canBorrow() {
        return borrowedBooks < maxBorrowLimit;
    }
}