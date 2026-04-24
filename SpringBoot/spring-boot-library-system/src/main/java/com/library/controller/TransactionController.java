package com.library.controller;

import com.library.dto.ApiResponse;
import com.library.dto.IssueRequestDTO;
import com.library.dto.PayFineRequestDTO;
import com.library.dto.ReturnRequestDTO;
import com.library.entity.Transaction;
import com.library.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {
    
    @Autowired
    private TransactionService transactionService;
    
    @PostMapping("/issue")
    public ResponseEntity<ApiResponse<Transaction>> issueBook(@Valid @RequestBody IssueRequestDTO request) {
        return ResponseEntity.ok(transactionService.issueBook(request));
    }
    
    @PostMapping("/return")
    public ResponseEntity<ApiResponse<Transaction>> returnBook(@Valid @RequestBody ReturnRequestDTO request) {
        return ResponseEntity.ok(transactionService.returnBook(request));
    }
    
    @PostMapping("/pay-fine")
    public ResponseEntity<ApiResponse<Transaction>> payFine(@Valid @RequestBody PayFineRequestDTO request) {
        return ResponseEntity.ok(transactionService.payFine(request.getMemberId(), request.getAmount(), request.getPaymentMethod()));
    }
    
    @GetMapping("/member/{memberId}")
    public ResponseEntity<ApiResponse<List<Transaction>>> getMemberTransactions(@PathVariable String memberId) {
        return ResponseEntity.ok(transactionService.getMemberTransactions(memberId));
    }
    
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Transaction>>> getAllTransactions() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }
    
    @GetMapping("/total-fines")
    public ResponseEntity<ApiResponse<Double>> getTotalFineCollected() {
        return ResponseEntity.ok(transactionService.getTotalFineCollected());
    }
}