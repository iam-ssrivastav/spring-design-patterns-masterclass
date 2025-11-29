package com.shivamsrivastav.designpatterns.behavioral.strategy;

/**
 * Concrete Strategy for PayPal Payment.
 *
 * @author Shivam Srivastav
 */
public class PayPalStrategy implements PaymentStrategy {

    private String emailId;
    private String password;

    public PayPalStrategy(String email, String pwd) {
        this.emailId = email;
        this.password = pwd;
    }

    @Override
    public void pay(double amount) {
        System.out.println(amount + " paid using PayPal.");
    }
}
