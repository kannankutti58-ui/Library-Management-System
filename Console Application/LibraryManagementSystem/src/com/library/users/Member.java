package com.library.users;

public class Member extends Person {

    private String membershipType; // REGULAR / PREMIUM
    private int borrowedBooks;

    public Member(String id, String name, String membershipType) {
        super(id, name);
        this.membershipType = membershipType;
        this.borrowedBooks = 0;
    }

    @Override
    public void showRole() {
        System.out.println("Role: Member");
    }

    public int getBorrowLimit() {
        return membershipType.equalsIgnoreCase("PREMIUM") ? 5 : 2;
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
}
