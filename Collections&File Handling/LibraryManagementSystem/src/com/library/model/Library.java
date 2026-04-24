package com.library.model;
import java.util.*;
public class Library {
    private List<Book> books = new ArrayList<>();
    private Map<String, Book> bookMap = new HashMap<>();
    public void addBook(Book b) {
        books.add(b);
        bookMap.put(b.getBookId(), b);
    }
    public Book findBook(String id) {
        return bookMap.get(id);
    }
    public void showAllBooks() {
        for (Book b : books) b.display();
    }
    public void searchByCategory(BookCategory category) {
        for (Book b : books) {
            if (b.getCategory() == category) {
                b.display();
            }
        }
    }
    public List<Book> getBooks() {
        return books;
    }
}