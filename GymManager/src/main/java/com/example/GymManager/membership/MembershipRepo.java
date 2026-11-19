package com.example.GymManager.membership;

import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipRepo extends JpaRepository<Membership, Long> {
    Optional<Membership> findByMemberIdAndStatus(Long memberId, MembershipStatus status);

    Optional<Membership> findByMemberIdAndPlanId(Long memberId, Long planId);
    
    List<Membership> findByMemberId(Long memberId);
    
}
