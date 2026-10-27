package com.example.GymManager.plan;

import org.springframework.stereotype.Service;

@Service 
public class PlanService {
    private final PlanRepo planRepo;

    public PlanService(PlanRepo planRepo) {
        this.planRepo = planRepo;
    }
}
