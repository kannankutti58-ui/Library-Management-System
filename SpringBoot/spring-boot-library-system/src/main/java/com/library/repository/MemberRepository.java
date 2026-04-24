package com.library.repository;

import com.library.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    
    Optional<Member> findByMemberId(String memberId);
    
    List<Member> findByMembershipType(String membershipType);
    
    @Query("SELECT m FROM Member m ORDER BY m.borrowedBooksCount DESC")
    List<Member> findTopBorrowers();
    
    boolean existsByMemberId(String memberId);
    
    List<Member> findByTotalFinesGreaterThan(double fine);
}