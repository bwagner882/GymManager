package com.example.GymManager.membership;

import java.time.LocalDate;
import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/members/{memberId}/memberships")
public class MembershipController {

    private final MembershipService membershipService;

    public MembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @GetMapping
    public List<MembershipResponse> getMemberships(@PathVariable Long memberId) {
        return membershipService.getMembershipsForMember(memberId).stream()
                .map(MembershipResponse::from)
                .toList();
    }

    @PostMapping
    public ResponseEntity<MembershipResponse> createMembership(
            @PathVariable Long memberId,
            @RequestBody CreateMembershipRequest request) {
        Membership membership = membershipService.createMembership(memberId, request.planId(), request.startDate());
        URI location = URI.create("/api/members/" + memberId + "/memberships/" + membership.getId());
        return ResponseEntity.created(location).body(MembershipResponse.from(membership));
    }

    @PostMapping("/{membershipId}/cancel")
    public MembershipResponse cancelMembership(@PathVariable Long memberId,
            @PathVariable Long membershipId) {
        return MembershipResponse.from(membershipService.cancelMembership(memberId, membershipId));
    }

    public record CreateMembershipRequest(Long planId, LocalDate startDate) {
    }

    public record MembershipResponse(Long id, Long planId, String planName,
            LocalDate startDate, LocalDate endDate, MembershipStatus status) {
        static MembershipResponse from(Membership m) {
            return new MembershipResponse(m.getId(), m.getPlan().getId(), m.getPlan().getName(),
                    m.getStartDate(), m.getEndDate(), m.getStatus());
        }
    }
}
