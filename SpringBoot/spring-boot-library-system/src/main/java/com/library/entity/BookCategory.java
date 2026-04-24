package com.library.entity;

public enum BookCategory {
    PROGRAMMING("Programming"),
    SCIENCE("Science"),
    HISTORY("History"),
    LITERATURE("Literature"),
    FICTION("Fiction"),
    NON_FICTION("Non-Fiction");

    private final String displayName;

    BookCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}