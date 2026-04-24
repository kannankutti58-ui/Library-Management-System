package com.library.model;
public class Book {
    private static int counter = 1;
    private String bookId;
    private String title;
    private String author;
    private BookCategory category;
    private boolean available;
    private int borrowCount; // 🔥 new
    public Book(String title, String author, BookCategory category) {
        String prefix = category.toString().substring(0, 2);
        this.bookId = prefix + String.format("%03d", counter++);
        this.title = title;
        this.author = author;
        this.category = category;
        this.available = true;
    }
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public BookCategory getCategory() { return category; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean status) { this.available = status; }
    public void incrementBorrowCount() { borrowCount++; }
    public int getBorrowCount() { return borrowCount; }
    public void display() {
        System.out.println(bookId + " | " + title + " | " + author +
                " | " + category + " | Borrowed: " + borrowCount +
                " | Available: " + available);
    }
}