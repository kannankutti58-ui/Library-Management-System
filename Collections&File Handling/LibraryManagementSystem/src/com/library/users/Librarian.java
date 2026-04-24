package com.library.users;

import com.library.model.*;

public class Librarian extends Person {

    public Librarian(String id, String name) {
        super(id, name);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Librarian");
    }

    //  approve issue
    public void approveIssue(Book b) {
        System.out.println(" Librarian Approved Issue for Book: " + b.getBookId());
    }

    //  add book
    public void addBook(Library lib, Book b) {
        lib.addBook(b);
        System.out.println(" Librarian added book: " + b.getBookId());
    }
}