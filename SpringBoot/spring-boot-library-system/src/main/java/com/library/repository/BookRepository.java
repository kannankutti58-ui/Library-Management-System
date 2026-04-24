package com.library.repository;

import com.library.entity.Book;
import com.library.entity.BookCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    Optional<Book> findByBookId(String bookId);
    
    List<Book> findByCategory(BookCategory category);
    
    List<Book> findByAvailableTrue();
    
    List<Book> findByAvailableFalse();
    
    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(b.author) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Book> searchBooks(@Param("keyword") String keyword);
    
    @Query("SELECT b FROM Book b ORDER BY b.borrowCount DESC")
    List<Book> findMostBorrowedBooks();
    
    boolean existsByBookId(String bookId);
    
    @Query("SELECT COUNT(b) FROM Book b WHERE b.available = true")
    long countAvailableBooks();
}