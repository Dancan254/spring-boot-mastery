package com.javaguy.corespringconcepts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * this app demonstrates core spring framework concepts:
 * 1. dependency injection and IOC
 * 2. Bean Lifecycle and scopes
 * 3. Configuration (Profiles and Properties)
 * 4. AOP $ Custom Aspects
 * 5. Spring Expression Language (SpEL)
 * Run with different profiles:
 * - mvn spring-boot:run -Dspring-boot.run.profiles=dev
 * - mvn spring-boot:run -Dspring-boot.run.profiles=prod
 * Access demo endpoints at http://localhost:8080/demo/*
 */

@SpringBootApplication
public class SpringConceptsApplication {

    static void main(String[] args) {
        SpringApplication.run(SpringConceptsApplication.class, args);

        System.out.println("\n==============================================");
        System.out.println("🚀 Core Spring Concepts Application Started!");
        System.out.println("==============================================");
        System.out.println("📚 Available Demo Endpoints:");
        System.out.println("   GET http://localhost:8080/demo/di");
        System.out.println("   GET http://localhost:8080/demo/lifecycle");
        System.out.println("   GET http://localhost:8080/demo/scopes");
        System.out.println("   GET http://localhost:8080/demo/aop");
        System.out.println("   GET http://localhost:8080/demo/spel");
        System.out.println("==============================================\n");
    }

}
