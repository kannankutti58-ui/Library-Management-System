package com.library.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String bookId;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String author;
    
    @Enumerated(EnumType.STRING)
    private BookCategory category;
    
    private boolean available;
    private int borrowCount;
    private String isbn;
    private int publicationYear;
    private double price;  // NEW - Book price
    
    public Book() {}
    
    public Book(String title, String author, BookCategory category) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.available = true;
        this.borrowCount = 0;
        this.price = setPriceByCategory(category);  // Set price based on category
        String prefix = category.toString().substring(0, 2);
        this.bookId = prefix + String.format("%03d", (int)(System.currentTimeMillis() % 1000));
    }
    
    private double setPriceByCategory(BookCategory category) {
        switch(category) {
            case PROGRAMMING: return 499.00;
            case SCIENCE: return 399.00;
            case HISTORY: return 299.00;
            case LITERATURE: return 249.00;
            case FICTION: return 199.00;
            default: return 299.00;
        }
    }
    
    // Getters
    public Long getId() { return id; }
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public BookCategory getCategory() { return category; }
    public boolean isAvailable() { return available; }
    public int getBorrowCount() { return borrowCount; }
    public String getIsbn() { return isbn; }
    public int getPublicationYear() { return publicationYear; }
    public double getPrice() { return price; }
    
    // Setters
    public void setId(Long id) { this.id = id; }
    public void setBookId(String bookId) { this.bookId = bookId; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setCategory(BookCategory category) { this.category = category; }
    public void setAvailable(boolean available) { this.available = available; }
    public void setBorrowCount(int borrowCount) { this.borrowCount = borrowCount; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }
    public void setPrice(double price) { this.price = price; }
}