package com.library.main;

import com.library.model.*;
import com.library.users.*;
import com.library.service.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library("City Library");
        LibraryService service = new LibraryService(library);

        int choice;

        do {
            System.out.println("\n===== ADVANCED LIBRARY SYSTEM  =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book by Title");
            System.out.println("6. View All Books");
            System.out.println("7. Total Books Count");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Book ID: ");
                    String bid = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Category (PROGRAMMING/SCIENCE/HISTORY/LITERATURE): ");
                    BookCategory category = BookCategory.valueOf(sc.nextLine().toUpperCase());

                    library.addBook(new Book(bid, title, author, category));
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    String mid = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Membership (REGULAR/PREMIUM): ");
                    String type = sc.nextLine();

                    service.addMember(new Member(mid, name, type));
                    break;

                case 3:
                    System.out.print("Member ID: ");
                    mid = sc.nextLine();
                    System.out.print("Book ID: ");
                    bid = sc.nextLine();
                    service.issueBook(mid, bid);
                    break;

                case 4:
                    System.out.print("Member ID: ");
                    mid = sc.nextLine();
                    System.out.print("Book ID: ");
                    bid = sc.nextLine();
                    System.out.print("Days Late: ");
                    int days = sc.nextInt();
                    service.returnBook(mid, bid, days);
                    break;

                case 5:
                    System.out.print("Enter Title: ");
                    library.searchByTitle(sc.nextLine());
                    break;

                case 6:
                    library.showAllBooks();
                    break;

                case 7:
                    System.out.println("Total Books: " + Book.getTotalBooks());
                    break;
            }

        } while (choice != 0);

        sc.close();
        System.out.println("Exiting System. Goodbye!");
    }
}
