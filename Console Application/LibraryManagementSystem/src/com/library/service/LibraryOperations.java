package com.library.service;

public interface LibraryOperations {
    void issueBook(String memberId, String bookId);
    void returnBook(String memberId, String bookId, int daysLate);
}
