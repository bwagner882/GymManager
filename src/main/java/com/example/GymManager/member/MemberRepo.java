package com.example.GymManager.member;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepo extends JpaRepository<Member, Long> {
    
    Optional<Member> findByEmail(String email);

    Optional<Member> findByLastName(String lastName);
}