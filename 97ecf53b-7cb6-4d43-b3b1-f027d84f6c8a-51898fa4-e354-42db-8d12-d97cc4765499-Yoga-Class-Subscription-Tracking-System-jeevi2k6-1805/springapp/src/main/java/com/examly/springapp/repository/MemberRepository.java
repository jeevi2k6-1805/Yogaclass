package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Member;

@Repository   // ✅ REQUIRED
public interface MemberRepository extends JpaRepository<Member, Long> {
}
