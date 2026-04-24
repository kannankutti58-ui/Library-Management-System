package com.library.model;

import java.util.ArrayList;
import java.util.HashMap;

public class Library {

    private String name;
    private ArrayList<Book> booksList;   // For iteration
    private HashMap<String, Book> booksMap; // For fast lookup by ID

    public Library(String name) {
        this.name = name;
        booksList = new ArrayList<>();
        booksMap = new HashMap<>();
    }

    public void addBook(Book book) {
        booksList.add(book);
        booksMap.put(book.getBookId(), book);
    }

    public Book findBook(String id) {
        return booksMap.get(id); // Fast lookup
    }

    public void searchByTitle(String title) {
        for (Book b : booksList) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.display();
            }
        }
    }

    public void showAllBooks() {
        for (Book b : booksList) {
            b.display();
        }
    }
}
