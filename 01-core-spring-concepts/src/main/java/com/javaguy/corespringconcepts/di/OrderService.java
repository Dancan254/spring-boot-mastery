package com.javaguy.corespringconcepts.di;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Order Service - Demonstrates CONSTRUCTOR INJECTION (BEST PRACTICE)
 *
 * WHY Constructor Injection?
 * 1. ✅ Immutability - Dependencies are final
 * 2. ✅ Required dependencies are clear
 * 3. ✅ Easy to test - Can create instance without Spring
 * 4. ✅ Prevents NullPointerException
 * 5. ✅ Detects circular dependencies at startup
 *
 * WHEN to use: ALWAYS for required dependencies (default choice)
 */

@Service
@Slf4j
public class OrderService {

    private final PaymentService paymentService;
    private final EmailService emailService;

    public OrderService(PaymentService paymentService, EmailService emailService){
        this.paymentService = paymentService;
        this.emailService = emailService;
        log.info("OrderService instance created with constructor injection");
    }

    public String processOrder(String orderId, double amount, String customerEmail){
        log.info("Processing order for ${} for customer {}", amount, customerEmail);

        //validate payment
        if(!paymentService.validatePayment(amount)){
            log.error("Invalid payment for order {}", orderId);
            return "Invalid payment";
        }

        //process payment using the injected payment service
        String paymentResult = paymentService.processPayment(orderId, amount);

        //send email
        emailService.sendOrderConfirmation(orderId, customerEmail);
        emailService.sendPaymentReceipt(orderId, amount, customerEmail);

        return paymentResult;
    }

    /**
     * Example method showing dependencies are never null
     */
    public void demonstrateNonNullDependencies() {
        // These will NEVER be null with constructor injection
        log.info("PaymentService is null? {}", paymentService == null);
        log.info("EmailService is null? {}", emailService == null);
    }
}
