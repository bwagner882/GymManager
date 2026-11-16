package com.example.GymManager.member;

import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MemberService {

    private final MemberRepo memberRepo;

    public MemberService(MemberRepo memberRepo) {
        this.memberRepo = memberRepo;
    }

    public Member registerMember(
            String firstName,
            String lastName,
            String email,
            String address,
            String phoneNumber,
            LocalDate dateOfBirth) {
        if (memberRepo.findByEmail(email).isPresent()) {
            throw new IllegalStateException("A member with this email already exists.");
        }

        Member member = new Member(firstName, lastName, email, address, phoneNumber, dateOfBirth);
        return memberRepo.save(member);
    }

    @Transactional(readOnly = true)
    public Member getMemberById(Long id) {
        return memberRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Member not found with id: " + id));
    }

    @Transactional (readOnly = true)
    public List<Member> getAllMembers() {
        return memberRepo.findAll();
    }   
}
