package com.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class IssueRequestDTO {
    
    @NotBlank(message = "Member ID is required")
    private String memberId;
    
    @NotBlank(message = "Book ID is required")
    private String bookId;
    
    @Positive(message = "Days must be positive")
    private int daysToReturn;
    
    // Getters
    public String getMemberId() { return memberId; }
    public String getBookId() { return bookId; }
    public int getDaysToReturn() { return daysToReturn; }
    
    // Setters
    public void setMemberId(String memberId) { this.memberId = memberId; }
    public void setBookId(String bookId) { this.bookId = bookId; }
    public void setDaysToReturn(int daysToReturn) { this.daysToReturn = daysToReturn; }
}