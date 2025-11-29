package com.shivamsrivastav.designpatterns.structural.adapter;

/**
 * Legacy Payment Gateway with an incompatible interface.
 *
 * @author Shivam Srivastav
 */
public class LegacyPaymentGateway {
    public void makePayment(double amount) {
        System.out.println("Processing payment of $" + amount + " via Legacy Gateway.");
    }
}
