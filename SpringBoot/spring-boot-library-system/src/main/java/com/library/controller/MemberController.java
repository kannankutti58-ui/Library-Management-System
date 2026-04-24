package com.library.controller;

import com.library.dto.MemberDTO;
import com.library.dto.ApiResponse;
import com.library.entity.Member;
import com.library.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/members")
@CrossOrigin(origins = "*")
public class MemberController {
    
    @Autowired
    private MemberService memberService;
    
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Member>> registerMember(@Valid @RequestBody MemberDTO memberDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.registerMember(memberDTO));
    }
    
    @GetMapping("/{memberId}")
    public ResponseEntity<ApiResponse<Member>> getMemberById(@PathVariable String memberId) {
        return ResponseEntity.ok(memberService.getMemberById(memberId));
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<Member>>> getAllMembers() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }
    
    @GetMapping("/top-borrowers")
    public ResponseEntity<ApiResponse<List<Member>>> getTopBorrowers() {
        return ResponseEntity.ok(memberService.getTopBorrowers());
    }
    
    @DeleteMapping("/{memberId}")
    public ResponseEntity<ApiResponse<String>> deleteMember(@PathVariable String memberId) {
        return ResponseEntity.ok(memberService.deleteMember(memberId));
    }
}