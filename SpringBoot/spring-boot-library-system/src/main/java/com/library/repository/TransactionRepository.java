package com.library.repository;

import com.library.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
    List<Transaction> findByMemberId(String memberId);
    
    List<Transaction> findByBookId(String bookId);
    
    List<Transaction> findByTransactionType(String type);
    
    @Query("SELECT SUM(t.fineAmount) FROM Transaction t")
    Double getTotalFineCollected();
    
    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.transactionType = 'ISSUE'")
    Long getTotalIssues();
}