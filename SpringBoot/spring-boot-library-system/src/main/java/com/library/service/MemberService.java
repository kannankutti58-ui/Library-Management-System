package com.library.service;

import com.library.dto.MemberDTO;
import com.library.dto.ApiResponse;
import com.library.entity.Member;
import com.library.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class MemberService {
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Transactional
    public ApiResponse<Member> registerMember(MemberDTO memberDTO) {
        try {
            if (memberRepository.existsByMemberId(memberDTO.getMemberId())) {
                return ApiResponse.error("Member ID already exists", "DUPLICATE_MEMBER");
            }
            Member member = new Member(memberDTO.getMemberId(), memberDTO.getName(), memberDTO.getMembershipType());
            member.setEmail(memberDTO.getEmail());
            member.setPhone(memberDTO.getPhone());
            Member savedMember = memberRepository.save(member);
            return ApiResponse.success(savedMember, "Member registered successfully");
        } catch (Exception e) {
            return ApiResponse.error("Failed to register member: " + e.getMessage(), "MEMBER_REG_ERROR");
        }
    }
    
    public ApiResponse<Member> getMemberById(String memberId) {
        Optional<Member> member = memberRepository.findByMemberId(memberId);
        return member.map(value -> ApiResponse.success(value, "Member found"))
                     .orElseGet(() -> ApiResponse.error("Member not found", "MEMBER_NOT_FOUND"));
    }
    
    public ApiResponse<List<Member>> getAllMembers() {
        return ApiResponse.success(memberRepository.findAll(), "Members retrieved");
    }
    
    public ApiResponse<List<Member>> getTopBorrowers() {
        return ApiResponse.success(memberRepository.findTopBorrowers(), "Top borrowers");
    }
    
    @Transactional
    public ApiResponse<String> deleteMember(String memberId) {
        Optional<Member> member = memberRepository.findByMemberId(memberId);
        if (member.isPresent()) {
            memberRepository.delete(member.get());
            return ApiResponse.success("Member deleted successfully", "SUCCESS");
        }
        return ApiResponse.error("Member not found", "MEMBER_NOT_FOUND");
    }
}