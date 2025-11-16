package com.javaguy.corespringconcepts.di;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Bad Practice Service - Demonstrates FIELD INJECTION (AVOID!)
 *
 * WHY Field Injection is BAD:
 * ❌ Cannot create instance without Spring (hard to test)
 * ❌ Dependencies are hidden (not visible in constructor/setter)
 * ❌ Can lead to NullPointerException
 * ❌ Cannot make fields final (no immutability)
 * ❌ Violates Single Responsibility if too many dependencies
 * ❌ Harder to detect circular dependencies
 *
 * WHEN to use: NEVER in production code!
 */
@Service
@Slf4j
public class BadPracticeService {
    @Autowired
    private EmailService emailService;
    @Autowired
    private AnotherService anotherService;

    public BadPracticeService(){
        log.info("BadPracticeService instance created using field injection");
        log.info("AnotherService: {}", anotherService);
        log.warn("EmailService: {}", emailService);
        log.warn("Email service is null in constructor? {}", emailService == null);
        log.warn("Another service is null in constructor? {}", anotherService == null);
    }

    public void doSomething(){
        if (emailService != null) {
            log.info("Sending email");
            emailService.sendOrderConfirmation("12345", "badpractice");
        }
        log.info("Doing something else");
    }
}

@Service
@Slf4j
class AnotherService{
    public void doWork(){
        log.info("Doing work");
    }
}
