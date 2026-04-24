package com.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class PayFineRequestDTO {
    
    @NotBlank(message = "Member ID is required")
    private String memberId;
    
    @Positive(message = "Amount must be positive")
    private double amount;
    
    @NotBlank(message = "Payment method is required")
    private String paymentMethod;
    
    // Getters
    public String getMemberId() { return memberId; }
    public double getAmount() { return amount; }
    public String getPaymentMethod() { return paymentMethod; }
    
    // Setters
    public void setMemberId(String memberId) { this.memberId = memberId; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}