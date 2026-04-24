package com.library.util;
import java.io.*;
import java.util.*;
import com.library.model.Book;
public class FileManager {
    public static void saveBooks(List<Book> books) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("books.txt"));
            for (Book b : books) {
                bw.write(
                        b.getBookId() + "," +
                        b.getTitle() + "," +
                        b.getCategory() + "," +
                        b.isAvailable() + "," +
                        b.getBorrowCount()
                );
                bw.newLine();
            }
            bw.close();
            System.out.println(" Data Saved Successfully!");
        } catch (Exception e) {
            System.out.println(" Error Saving File!");
        }
    }
}