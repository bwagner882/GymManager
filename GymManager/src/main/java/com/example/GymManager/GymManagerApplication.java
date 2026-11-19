package com.example.GymManager;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.example.GymManager.member.Member;
import com.example.GymManager.member.MemberRepo;
import com.example.GymManager.plan.Plan;
import com.example.GymManager.plan.PlanRepo;
import com.example.GymManager.membership.MembershipRepo;
import com.example.GymManager.membership.Membership;

@SpringBootApplication
@EnableScheduling
public class GymManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(GymManagerApplication.class, args);
	}

	@Bean
	CommandLineRunner seedData(PlanRepo planRepo, MemberRepo memberRepo, MembershipRepo membershipRepo) {
		return args -> {
			if (planRepo.count() == 0) {
				planRepo.save(new Plan(null, "Monthly", 49.99, 1)); // null id → DB generates it
				planRepo.save(new Plan(null, "Quarterly", 119.99, 3));
				planRepo.save(new Plan(null, "Annual", 349.99, 12));
			}
			if (memberRepo.count() == 0) {
				// Add some sample members
				memberRepo.save(new Member("John", "Doe", "john.doe@example.com", "123 Main St", "555-1234",
						LocalDate.of(1990, 1, 1)));
				memberRepo.save(new Member("Jane", "Smith", "jane.smith@example.com", "456 Oak Ave", "555-5678",
						LocalDate.of(1985, 5, 15)));
				memberRepo.save(new Member("Alice", "Johnson", "alice.johnson@example.com", "789 Pine Rd", "555-9012",
						LocalDate.of(1992, 8, 20)));
				memberRepo.save(new Member("Bob", "Brown", "bob.brown@example.com", "101 Elm St", "555-3456",
						LocalDate.of(1988, 12, 10)));
				memberRepo.findByEmail("john.doe@example.com").ifPresent(member -> {
					member.setIsActive(false);
					memberRepo.save(member);
				});
				memberRepo.findByEmail("jane.smith@example.com").ifPresent(member -> {
					member.setIsArchived(true);
					member.setIsActive(false);
					memberRepo.save(member);
				});
			}
			if (membershipRepo.count() == 0) {
				memberRepo.findByEmail("bob.brown@example.com")
						.ifPresent(bob -> planRepo.findByName("Monthly").ifPresent(monthly -> {
							LocalDate start = LocalDate.now().minusMonths(2);
							membershipRepo.save(new Membership(bob, monthly, start, start.plusMonths(1)));
						}));
			}

		};
	}

}
