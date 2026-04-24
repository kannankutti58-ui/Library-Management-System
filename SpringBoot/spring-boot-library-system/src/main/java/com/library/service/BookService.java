package com.library.service;

import com.library.dto.BookDTO;
import com.library.dto.ApiResponse;
import com.library.entity.Book;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    
    @Autowired
    private BookRepository bookRepository;
    
    @Transactional
    public ApiResponse<Book> addBook(BookDTO bookDTO) {
        try {
            Book book = new Book(bookDTO.getTitle(), bookDTO.getAuthor(), bookDTO.getCategory());
            if (bookDTO.getIsbn() != null) book.setIsbn(bookDTO.getIsbn());
            if (bookDTO.getPublicationYear() > 0) book.setPublicationYear(bookDTO.getPublicationYear());
            Book savedBook = bookRepository.save(book);
            return ApiResponse.success(savedBook, "Book added successfully");
        } catch (Exception e) {
            return ApiResponse.error("Failed to add book: " + e.getMessage(), "BOOK_ADD_ERROR");
        }
    }
    
    public ApiResponse<List<Book>> getAllBooks() {
        return ApiResponse.success(bookRepository.findAll(), "Books retrieved successfully");
    }
    
    public ApiResponse<Book> getBookById(String bookId) {
        Optional<Book> book = bookRepository.findByBookId(bookId);
        return book.map(value -> ApiResponse.success(value, "Book found"))
                   .orElseGet(() -> ApiResponse.error("Book not found", "BOOK_NOT_FOUND"));
    }
    
    public ApiResponse<List<Book>> getAvailableBooks() {
        return ApiResponse.success(bookRepository.findByAvailableTrue(), "Available books retrieved");
    }
    
    public ApiResponse<List<Book>> searchBooks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllBooks();
        }
        return ApiResponse.success(bookRepository.searchBooks(keyword), "Search results");
    }
    
    public ApiResponse<List<Book>> getMostBorrowedBooks() {
        return ApiResponse.success(bookRepository.findMostBorrowedBooks(), "Most borrowed books");
    }
    
    @Transactional
    public ApiResponse<String> deleteBook(String bookId) {
        Optional<Book> book = bookRepository.findByBookId(bookId);
        if (book.isPresent()) {
            if (!book.get().isAvailable()) {
                return ApiResponse.error("Cannot delete book that is currently issued", "BOOK_ISSUED");
            }
            bookRepository.delete(book.get());
            return ApiResponse.success("Book deleted successfully", "SUCCESS");
        }
        return ApiResponse.error("Book not found", "BOOK_NOT_FOUND");
    }
}