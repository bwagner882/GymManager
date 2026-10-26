package com.example.GymManager.membership;

import com.example.GymManager.member.Member;
import com.example.GymManager.plan.Plan;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "memberships")
public class Membership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "plan_id", nullable = false)
    private Plan plan;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MembershipStatus status = MembershipStatus.ACTIVE;

    protected Membership() {}

    public Membership(Member member, Plan plan, LocalDate startDate) {
        this.member = member;
        this.plan = plan;
        this.startDate = startDate;
        this.endDate = startDate.plusMonths(1); // Assuming a default duration of 1 month for the membership
        //come back to this later to set the end date based on the plan's duration
    }

    public Long getId() { return id; }

    public Member getMember() { return member; }
    public Plan getPlan() { return plan; }

    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }

    public MembershipStatus getStatus() { return status; }
    public void setStatus(MembershipStatus status) { this.status = status; }
}