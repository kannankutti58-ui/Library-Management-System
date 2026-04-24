package com.library.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "members")
public class Member {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String memberId;
    
    @Column(nullable = false)
    private String name;
    
    private String email;
    private String phone;
    private String membershipType;
    private int borrowedBooksCount;
    private int maxBorrowLimit;
    private double totalFines;
    private LocalDateTime registrationDate;
    
    @ElementCollection
    private List<String> borrowingHistory;
    
    public Member() {}
    
    public Member(String memberId, String name, String membershipType) {
        this.memberId = memberId;
        this.name = name;
        this.membershipType = membershipType;
        this.borrowedBooksCount = 0;
        this.maxBorrowLimit = membershipType.equals("PREMIUM") ? 10 : 5;
        this.totalFines = 0;
        this.registrationDate = LocalDateTime.now();
        this.borrowingHistory = new ArrayList<>();
    }
    
    // Getters
    public Long getId() { return id; }
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getMembershipType() { return membershipType; }
    public int getBorrowedBooksCount() { return borrowedBooksCount; }
    public int getMaxBorrowLimit() { return maxBorrowLimit; }
    public double getTotalFines() { return totalFines; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public List<String> getBorrowingHistory() { return borrowingHistory; }
    
    // Setters
    public void setId(Long id) { this.id = id; }
    public void setMemberId(String memberId) { this.memberId = memberId; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }
    public void setBorrowedBooksCount(int borrowedBooksCount) { this.borrowedBooksCount = borrowedBooksCount; }
    public void setMaxBorrowLimit(int maxBorrowLimit) { this.maxBorrowLimit = maxBorrowLimit; }
    public void setTotalFines(double totalFines) { this.totalFines = totalFines; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }
    public void setBorrowingHistory(List<String> borrowingHistory) { this.borrowingHistory = borrowingHistory; }
}