package com.library.transactions;

import com.library.users.Member;
import com.library.model.Book;

public class Transaction {

    private Member member;
    private Book book;
    private int daysLate;

    public Transaction(Member member, Book book, int daysLate) {
        this.member = member;
        this.book = book;
        this.daysLate = daysLate;
    }

    public int getDaysLate() {
        return daysLate;
    }
}
