package com.example.GymManager.membership;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;

public interface MembershipRepo extends JpaRepository<Membership, Long> {

    boolean existsByMemberIdAndStatus(Long memberId, MembershipStatus status);

    List<Membership> findByMemberId(Long memberId);

    List<Membership> findByStatusAndEndDateBefore(MembershipStatus status, LocalDate date);

}
