package com.library.main;

import com.library.model.*;
import com.library.users.*;
import com.library.console.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> users = new HashMap<>();
        HashMap<String, String> memberPasswords = new HashMap<>();
        Library lib = new Library();
        LibraryService service = new LibraryService(lib);
        Librarian librarian = new Librarian("L1", "Admin");
        
        // Add some sample books
        lib.addBook(new Book("Java Programming", "James Gosling", BookCategory.PROGRAMMING));
        lib.addBook(new Book("Python Crash Course", "Eric Matthes", BookCategory.PROGRAMMING));
        lib.addBook(new Book("A Brief History of Time", "Stephen Hawking", BookCategory.SCIENCE));
        lib.addBook(new Book("The Art of War", "Sun Tzu", BookCategory.HISTORY));
        lib.addBook(new Book("Pride and Prejudice", "Jane Austen", BookCategory.LITERATURE));
        
        int mainChoice;
        do {
            System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("0. Exit");
            System.out.println("===============================================");
            System.out.print("Choice: ");
            mainChoice = sc.nextInt();
            sc.nextLine();
            
            if (mainChoice == 1) {
                System.out.print("Username: ");
                String u = sc.nextLine();
                System.out.print("Password: ");
                String p = sc.nextLine();
                System.out.print("Membership Type (REGULAR/PREMIUM): ");
                String type = sc.nextLine().toUpperCase();
                
                users.put(u, p);
                memberPasswords.put(u, p);
                Member newMember = new Member(u, u, type);
                service.addMember(newMember);
                System.out.println("Registration Successful! Member ID: " + u);
                System.out.println("   Membership Type: " + type);
                System.out.println("   Max Borrow Limit: " + (type.equals("PREMIUM") ? 10 : 5));
                
            } else if (mainChoice == 2) {
                System.out.print("Username: ");
                String u = sc.nextLine();
                System.out.print("Password: ");
                String p = sc.nextLine();
                
                if (!users.containsKey(u) || !users.get(u).equals(p)) {
                    System.out.println("Invalid Login!");
                    continue;
                }
                
                System.out.print("Login as [ADMIN/MEMBER]: ");
                String role = sc.nextLine().toUpperCase();
                
                if (role.equals("ADMIN")) {
                    int ch;
                    do {
                        System.out.println("\n========== ADMIN DASHBOARD ==========");
                        System.out.println("1. Add New Book");
                        System.out.println("2. View All Books");
                        System.out.println("3. View Transaction History");
                        System.out.println("4. View Most Borrowed Books (Real-time)");
                        System.out.println("5. View Top Rated Books");
                        System.out.println("6. View Overdue Books Report");
                        System.out.println("7. View Top Borrowers Leaderboard");
                        System.out.println("8. View Revenue Report");
                        System.out.println("9. Search Book by Category");
                        System.out.println("10. Save All Data to File");
                        System.out.println("0. Logout");
                        System.out.println("=====================================");
                        System.out.print("Choice: ");
                        ch = sc.nextInt();
                        sc.nextLine();
                        
                        switch (ch) {
                            case 1:
                                System.out.print("Title: ");
                                String t = sc.nextLine();
                                System.out.print("Author: ");
                                String a = sc.nextLine();
                                System.out.print("Genre [PROGRAMMING/SCIENCE/HISTORY/LITERATURE]: ");
                                BookCategory cat = BookCategory.valueOf(sc.nextLine().toUpperCase());
                                librarian.addBook(lib, new Book(t, a, cat));
                                break;
                                
                            case 2:
                                System.out.println("\nALL BOOKS IN LIBRARY");
                                lib.showAllBooks();
                                break;
                                
                            case 3:
                                service.showTransactions();
                                break;
                                
                            case 4:
                                service.showMostBorrowed();
                                break;
                                
                            case 5:
                                service.showTopRated();
                                break;
                                
                            case 6:
                                service.showOverdueBooksReport();
                                break;
                                
                            case 7:
                                service.showTopBorrowers();
                                break;
                                
                            case 8:
                                service.showRevenueReport();
                                break;
                                
                            case 9:
                                System.out.print("Enter Category [PROGRAMMING/SCIENCE/HISTORY/LITERATURE]: ");
                                BookCategory searchCat = BookCategory.valueOf(sc.nextLine().toUpperCase());
                                System.out.println("\nBOOKS IN " + searchCat + " CATEGORY");
                                lib.searchByCategory(searchCat);
                                break;
                                
                            case 10:
                                service.saveDataToFile();
                                break;
                        }
                    } while (ch != 0);
                    
                } else if (role.equals("MEMBER")) {
                    Member currentMember = service.findMember(u);
                    if (currentMember == null) {
                        System.out.println("Member not found!");
                        continue;
                    }
                    
                    service.resetDashboardFlag();
                    service.showMemberDashboard(currentMember, true);
                    
                    int memberChoice;
                    do {
                        System.out.println("\n========== MEMBER DASHBOARD ==========");
                        System.out.println("1. Browse All Books");
                        System.out.println("2. Issue Book (with due date)");
                        System.out.println("3. Return Book");
                        System.out.println("4. Reserve a Book");
                        System.out.println("5. View My Borrowing History");
                        System.out.println("6. View Currently Borrowed Books");
                        System.out.println("7. Pay Fines");
                        System.out.println("8. Rate a Book");
                        System.out.println("9. Get Book Recommendations");
                        System.out.println("10. View Payment History");
                        System.out.println("11. Search Books by Category");
                        System.out.println("12. Show Dashboard Again");
                        System.out.println("0. Logout");
                        System.out.println("=====================================");
                        System.out.print("Choice: ");
                        memberChoice = sc.nextInt();
                        sc.nextLine();
                        
                        switch (memberChoice) {
                            case 1:
                                System.out.println("\nALL BOOKS IN LIBRARY");
                                lib.showAllBooks();
                                break;
                                
                            case 2:
                                System.out.print("Enter Book ID to Issue: ");
                                String issueId = sc.nextLine();
                                System.out.print("Enter number of days to borrow (max 15): ");
                                int days = sc.nextInt();
                                sc.nextLine();
                                if (days > 15) days = 15;
                                service.issueBookWithDueDate(currentMember.getId(), issueId, days);
                                break;
                                
                            case 3:
                                System.out.print("Enter Book ID to Return: ");
                                String returnId = sc.nextLine();
                                System.out.print("Enter days late (0 if on time): ");
                                int lateDays = sc.nextInt();
                                sc.nextLine();
                                double fine = service.returnBookWithFine(currentMember.getId(), returnId, lateDays);
                                if (fine > 0) {
                                    System.out.println("Fine added to your account: ₹" + fine);
                                }
                                break;
                                
                            case 4:
                                System.out.print("Enter Book ID to Reserve: ");
                                String reserveId = sc.nextLine();
                                service.reserveBook(currentMember.getId(), reserveId);
                                break;
                                
                            case 5:
                                currentMember.showBorrowingHistory();
                                break;
                                
                            case 6:
                                System.out.println("\n========== CURRENTLY BORROWED BOOKS ==========");
                                Map<String, Date> borrowed = currentMember.getBorrowedBooksWithDueDate();
                                if (borrowed.isEmpty()) {
                                    System.out.println("No books currently borrowed.");
                                } else {
                                    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                                    for (Map.Entry<String, Date> entry : borrowed.entrySet()) {
                                        Book b = lib.findBook(entry.getKey());
                                        System.out.println("Book: " + (b != null ? b.getTitle() : "Unknown") + 
                                                         " | Due: " + sdf.format(entry.getValue()));
                                    }
                                }
                                System.out.println("==============================================");
                                break;
                                
                            case 7:
                                if (currentMember.getTotalFines() > 0) {
                                    System.out.println("\n========== FINE PAYMENT ==========");
                                    System.out.println("Total Pending Fine: ₹" + currentMember.getTotalFines());
                                    System.out.print("Pay full amount? (yes/no): ");
                                    String payChoice = sc.nextLine();
                                    if (payChoice.equalsIgnoreCase("yes")) {
                                        System.out.print("Payment Method [CASH/GPAY/CARD]: ");
                                        String method = sc.nextLine();
                                        currentMember.payFine(currentMember.getTotalFines(), method);
                                    }
                                } else {
                                    System.out.println("\nNo pending fines!");
                                }
                                break;
                                
                            case 8:
                                System.out.print("Enter Book ID to Rate: ");
                                String rateId = sc.nextLine();
                                Book bookToRate = lib.findBook(rateId);
                                if (bookToRate != null) {
                                    System.out.print("Rating (1-5 stars): ");
                                    int rating = sc.nextInt();
                                    sc.nextLine();
                                    if (rating >= 1 && rating <= 5) {
                                        service.addRating(rateId, rating);
                                    } else {
                                        System.out.println("Invalid rating! Please rate between 1-5.");
                                    }
                                } else {
                                    System.out.println("Book not found!");
                                }
                                break;
                                
                            case 9:
                                service.recommendBooks(currentMember.getId());
                                break;
                                
                            case 10:
                                currentMember.showPaymentHistory();
                                break;
                                
                            case 11:
                                System.out.print("Enter Category [PROGRAMMING/SCIENCE/HISTORY/LITERATURE]: ");
                                try {
                                    BookCategory searchCat = BookCategory.valueOf(sc.nextLine().toUpperCase());
                                    System.out.println("\nBOOKS IN " + searchCat + " CATEGORY");
                                    lib.searchByCategory(searchCat);
                                } catch (IllegalArgumentException e) {
                                    System.out.println("Invalid category!");
                                }
                                break;
                                
                            case 12:
                                service.showMemberDashboard(currentMember, true);
                                break;
                        }
                    } while (memberChoice != 0);
                    
                    System.out.println("\nLogging out...\n");
                }
            }
        } while (mainChoice != 0);
        
        System.out.println("\nThank you for using Library Management System!");
        sc.close();
    }
}