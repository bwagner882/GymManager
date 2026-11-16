package com.example.GymManager.member;

import java.time.LocalDate;
import java.net.URI;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/{memberId}")
    public MemberResponse getMemberById(@PathVariable Long memberId) {
        return MemberResponse.from(memberService.getMemberById(memberId));
    }

    @GetMapping()
    public List<MemberResponse> getAllMembers(){
        return memberService.getAllMembers().stream().map(MemberResponse::from).toList();
    }

    @PostMapping
    public ResponseEntity<MemberResponse> createMember(@RequestBody CreateMemberRequest request) {
        Member member = memberService.registerMember(
                request.firstName(),
                request.lastName(),
                request.email(),
                request.address(),
                request.phoneNumber(),
                request.dateOfBirth());

        URI location = URI.create("/api/members/" + member.getId());
        return ResponseEntity.created(location).body(MemberResponse.from(member));
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ApiError> handleNotFound(NoSuchElementException exception) {
        return ResponseEntity.status(404).body(new ApiError(exception.getMessage()));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiError> handleConflict(IllegalStateException exception) {
        return ResponseEntity.status(409).body(new ApiError(exception.getMessage()));
    }

    public record CreateMemberRequest(
            String firstName,
            String lastName,
            String email,
            String address,
            String phoneNumber,
            LocalDate dateOfBirth) {
    }

    public record MemberResponse(
            Long id,
            String firstName,
            String lastName,
            String email,
            String address,
            String phoneNumber,
            LocalDate dateOfBirth,
            LocalDate joinedAt,
            LocalDate updatedAt,
            boolean active,
            boolean archived) {

        static MemberResponse from(Member member) {
            return new MemberResponse(
                    member.getId(),
                    member.getFirstName(),
                    member.getLastName(),
                    member.getEmail(),
                    member.getAddress(),
                    member.getPhoneNumber(),
                    member.getDateOfBirth(),
                    member.getJoinedAt(),
                    member.getUpdatedAt(),
                    member.isActive(),
                    member.isArchived());
        }
    }

    public record ApiError(String message) {
    }
}