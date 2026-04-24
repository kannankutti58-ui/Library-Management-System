package com.library.service;

import com.library.model.*;
import com.library.users.*;
import com.library.transactions.*;

import java.util.ArrayList;
import java.util.HashMap;

public class LibraryService implements LibraryOperations {

    private Library library;
    private ArrayList<Member> membersList;  // iteration
    private HashMap<String, Member> membersMap; // fast lookup

    public LibraryService(Library library) {
        this.library = library;
        membersList = new ArrayList<>();
        membersMap = new HashMap<>();
    }

    public void addMember(Member member) {
        membersList.add(member);
        membersMap.put(member.getId(), member);
    }

    private Member findMember(String id) {
        return membersMap.get(id);
    }

    @Override
    public void issueBook(String memberId, String bookId) {

        Member member = findMember(memberId);
        Book book = library.findBook(bookId);

        if (member != null && book != null && book.isAvailable()) {

            if (member.getBorrowedBooks() < member.getBorrowLimit()) {
                book.setAvailable(false);
                member.incrementBorrow();
                System.out.println("Book Issued Successfully");
            } else {
                System.out.println("Borrow Limit Reached!");
            }

        } else {
            System.out.println("Issue Failed!");
        }
    }

    @Override
    public void returnBook(String memberId, String bookId, int daysLate) {

        Member member = findMember(memberId);
        Book book = library.findBook(bookId);

        if (member != null && book != null && !book.isAvailable()) {

            book.setAvailable(true);
            member.decrementBorrow();

            FineStrategy strategy = member.getMembershipType().equalsIgnoreCase("PREMIUM")
                    ? new PremiumFine() : new RegularFine();

            int fine = strategy.calculateFine(daysLate);

            System.out.println("Book Returned Successfully");

            if (fine > 0) {
                System.out.println("Late by " + (daysLate - 15) + " days.");
                System.out.println("Fine Amount: ₹" + fine);
            } else {
                System.out.println("Returned within allowed 15 days. No Fine.");
            }

        } else {
            System.out.println("Return Failed!");
        }
    }
}
