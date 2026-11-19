package com.example.GymManager.membership;

import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.GymManager.member.Member;
import com.example.GymManager.member.MemberRepo;
import com.example.GymManager.plan.Plan;
import com.example.GymManager.plan.PlanRepo;

@Service
@Transactional
public class MembershipService {
    private final MembershipRepo membershipRepo;
    private final MemberRepo memberRepo;
    private final PlanRepo planRepo;

    public MembershipService(
            MembershipRepo membershipRepo,
            MemberRepo memberRepo,
            PlanRepo planRepo) {
        this.membershipRepo = membershipRepo;
        this.memberRepo = memberRepo;
        this.planRepo = planRepo;
    }

    @Transactional(readOnly = true)
    public List<Membership> getMembershipsForMember(Long memberId) {
        if (memberId == null) {
            throw new IllegalArgumentException("Member ID cannot be null.");
        }
        if (!memberRepo.existsById(memberId)) {
            throw new NoSuchElementException("Member not found with id: " + memberId);
        } else {
            return membershipRepo.findByMemberId(memberId);
        }
    }

    public Membership createMembership(Long memberId, Long planId, LocalDate startDate) {
        if (startDate == null) {
            throw new IllegalArgumentException("Start date cannot be null.");
        }

        Member member = memberRepo.findById(memberId)
                .orElseThrow(() -> new NoSuchElementException("Member not found with id: " + memberId));
        if (membershipRepo.existsByMemberIdAndStatus(memberId, MembershipStatus.ACTIVE)) {
            throw new IllegalStateException("Member already has an active membership.");
        }

        Plan plan = planRepo.findById(planId)
                .orElseThrow(() -> new NoSuchElementException("Plan not found with id: " + planId));

        Integer durationMonths = plan.getDuration();
        if (durationMonths == null || durationMonths <= 0) {
            throw new IllegalArgumentException("Plan duration must be a positive integer.");
        }

        LocalDate endDate = startDate.plusMonths(durationMonths);
        Membership membership = new Membership(member, plan, startDate, endDate);
        return membershipRepo.save(membership);

    }

    @Transactional(readOnly = true)
    public Membership getMembershipById(Long membershipId) {
        return membershipRepo.findById(membershipId)
                .orElseThrow(() -> new NoSuchElementException("Membership not found with id: " + membershipId));
    }

    @Transactional(readOnly = true)
    public int expireOverdueMemberships() {
        List<Membership> overdue = membershipRepo.findByStatusAndEndDateBefore(
                MembershipStatus.ACTIVE, LocalDate.now());
        overdue.forEach(m -> m.setStatus(MembershipStatus.EXPIRED));
        return overdue.size();
    }

    public Membership cancelMembership(Long memberId, Long membershipId) {
        Membership membership = membershipRepo.findById(membershipId)
                .filter(m -> m.getMember().getId().equals(memberId))
                .orElseThrow(() -> new NoSuchElementException(
                        "Membership " + membershipId + " not found for member " + memberId));

        if (membership.getStatus() != MembershipStatus.ACTIVE) {
            throw new IllegalStateException("Only active memberships can be cancelled.");
        }

        membership.setStatus(MembershipStatus.CANCELLED);
        return membership; 
    }

}
