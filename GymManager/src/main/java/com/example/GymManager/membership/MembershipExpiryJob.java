package com.example.GymManager.membership;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component 
public class MembershipExpiryJob {

    private static final Logger log = LoggerFactory.getLogger(MembershipExpiryJob.class);
    private final MembershipService membershipService;

    public MembershipExpiryJob(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @EventListener (ApplicationReadyEvent.class)
    public void expireOnStartup(){
        runExpiry("startup");
    }

    private void runExpiry(String trigger){
        int expiredCount = membershipService.expireOverdueMemberships();
        log.info("Membership expiry ({}): expired {} membership(s)", trigger, expiredCount);
    }
    
}
