package com.library.users;
public abstract class Person {
    protected String id;
    protected String name;
    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }
    public abstract void showRole();
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
}