package com.shivamsrivastav.designpatterns.controller;

import com.shivamsrivastav.designpatterns.structural.adapter.LegacyPaymentGateway;
import com.shivamsrivastav.designpatterns.structural.adapter.PaymentAdapter;
import com.shivamsrivastav.designpatterns.structural.adapter.PaymentProcessor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller to demonstrate Adapter Pattern.
 * <p>
 * <b>Why this pattern?</b>
 * This controller demonstrates the <b>Adapter Pattern</b> by exposing a modern
 * REST endpoint
 * that internally uses a legacy payment gateway via an adapter.
 * </p>
 *
 * @author Shivam Srivastav
 */
@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @PostMapping("/legacy")
    public String processLegacyPayment(@RequestParam double amount) {
        // Adapter Pattern
        LegacyPaymentGateway legacyGateway = new LegacyPaymentGateway();
        PaymentProcessor adapter = new PaymentAdapter(legacyGateway);

        adapter.processPayment(amount);

        return "Processed legacy payment of $" + amount;
    }
}
