package com.library.model;

public class Book {

    private String bookId;
    private String title;
    private String author;
    private BookCategory category;
    private boolean available;
    private static int totalBooks = 0;

    public Book(String bookId, String title, String author, BookCategory category) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.available = true;
        totalBooks++;
    }

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean status) {
        this.available = status;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public void display() {
        System.out.println(bookId + " | " + title + " | " + author +
                " | " + category + " | Available: " + available);
    }
}
