package com.library.users;

public class Librarian extends Person {

    public Librarian(String id, String name) {
        super(id, name);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Librarian");
    }
}
