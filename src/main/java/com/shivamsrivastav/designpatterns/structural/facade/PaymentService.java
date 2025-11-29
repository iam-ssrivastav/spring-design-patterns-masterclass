package com.shivamsrivastav.designpatterns.structural.facade;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    public boolean processPayment(String orderId) {
        System.out.println("Processing payment for Order " + orderId);
        return true;
    }
}
