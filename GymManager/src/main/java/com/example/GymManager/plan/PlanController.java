package com.example.GymManager.plan;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/plans")
public class PlanController {

    // TODO: a final PlanService field + a constructor that sets it
    //       (same as MemberController lines 20-24)
    final PlanService planService;
    
    PlanController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    public List<PlanResponse> getAllPlans() {
        return planService.getAllPlans().stream()
                .map(PlanResponse::from)
                .toList();
    }

    public record PlanResponse(Long id, String name, Double price, Integer duration) {
        static PlanResponse from(Plan plan) {
            return new PlanResponse(plan.getId(), plan.getName(), plan.getPrice(), plan.getDuration());
        }
    }
}
