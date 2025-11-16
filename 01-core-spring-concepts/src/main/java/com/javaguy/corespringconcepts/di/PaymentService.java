package com.javaguy.corespringconcepts.di;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * This is the service(class) to be injected
 * It will be injected to the Order service to demo how di works
 */
@Service
@Slf4j
public class PaymentService {

    public PaymentService(){
        log.info("PaymentService instance created");
    }

    /**
     *
     * @param orderId order identifier
     * @param amount order amount
     * @return payment confirmation message
     */
    public String processPayment(String orderId, double amount){
        log.info("Processing payment for ${} for order {}", amount, orderId);

        return String.format("Payment processed for order %s price $%.2f", orderId, amount);
    }

    public boolean validatePayment(double amount){
        log.info("Validating payment for ${}", amount);
        return amount > 0;
    }
}