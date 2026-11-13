package com.example.GymManager.plan;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepo extends JpaRepository<Plan, Long> {
    
    Optional<Plan> findByPrice(Double price);

    Optional<Plan> findByName(String name);
}
