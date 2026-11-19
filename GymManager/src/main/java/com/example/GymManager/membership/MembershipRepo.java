package com.example.GymManager.membership;

import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipRepo extends JpaRepository<Membership, Long> {
    Optional<Membership> findByMemberIdAndStatus(Long memberId, MembershipStatus status);

    boolean existsByMemberIdAndPlanIdAndStatus(Long memberId, Long planId, MembershipStatus status);

    List<Membership> findByMemberId(Long memberId);

}
