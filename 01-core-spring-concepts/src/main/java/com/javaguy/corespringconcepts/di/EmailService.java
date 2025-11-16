package com.javaguy.corespringconcepts.di;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Email Service to be injected
 */
@Service
@Slf4j
public class EmailService {
    public EmailService(){
        log.info("EmailService instance created");
    }

    public void sendOrderConfirmation(String orderId, String customerEmail) {
        log.info("Sending order confirmation email to {}", customerEmail);
        log.info("Order ID: {} has been confirmed", orderId);
        //sim email sending
        System.out.println("📧 Email sent to: " + customerEmail);
    }

    public void sendPaymentReceipt(String orderId, double amount, String customerEmail) {
        log.info("Sending payment receipt of ${} to: {}", amount, customerEmail);
        System.out.println("🧾 Receipt sent to: " + customerEmail);
    }
}
