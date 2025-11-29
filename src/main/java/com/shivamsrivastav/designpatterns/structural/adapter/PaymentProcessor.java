package com.shivamsrivastav.designpatterns.structural.adapter;

/**
 * Target Interface for Payment Processing.
 *
 * @author Shivam Srivastav
 */
public interface PaymentProcessor {
    void processPayment(double amount);
}
