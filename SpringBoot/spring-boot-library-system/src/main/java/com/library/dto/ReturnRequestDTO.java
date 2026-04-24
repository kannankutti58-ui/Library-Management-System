package com.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class ReturnRequestDTO {
    
    @NotBlank(message = "Member ID is required")
    private String memberId;
    
    @NotBlank(message = "Book ID is required")
    private String bookId;
    
    @PositiveOrZero(message = "Days late cannot be negative")
    private int daysLate;
    
    private String paymentMethod;  // NEW - CASH, GPAY, CARD, UPI
    
    // Getters
    public String getMemberId() { return memberId; }
    public String getBookId() { return bookId; }
    public int getDaysLate() { return daysLate; }
    public String getPaymentMethod() { return paymentMethod; }
    
    // Setters
    public void setMemberId(String memberId) { this.memberId = memberId; }
    public void setBookId(String bookId) { this.bookId = bookId; }
    public void setDaysLate(int daysLate) { this.daysLate = daysLate; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}