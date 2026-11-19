package com.example.GymManager.membership;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipRepo extends JpaRepository<Membership, Long> {

    boolean existsByMemberIdAndStatus(Long memberId, MembershipStatus status);

    List<Membership> findByMemberId(Long memberId);

}
