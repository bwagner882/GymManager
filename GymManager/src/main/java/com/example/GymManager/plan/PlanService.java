package com.example.GymManager.plan;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service 
public class PlanService {
    private final PlanRepo planRepo;

    public PlanService(PlanRepo planRepo) {
        this.planRepo = planRepo;
    }

    @Transactional(readOnly = true)
    public List<Plan> getAllPlans() {
        return planRepo.findAll();
    }
}
