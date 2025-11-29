package com.shivamsrivastav.designpatterns.behavioral.strategy;

import org.springframework.stereotype.Service;

/**
 * Context class that uses a Strategy.
 * <p>
 * <b>Why this pattern?</b>
 * The Strategy pattern defines a family of algorithms, encapsulates each one,
 * and makes them interchangeable.
 * It lets the algorithm vary independently from clients that use it (e.g.,
 * switching between Credit Card and PayPal).
 * </p>
 *
 * @author Shivam Srivastav
 */
@Service
public class CheckoutService {

    public void processOrder(double amount, PaymentStrategy paymentStrategy) {
        paymentStrategy.pay(amount);
    }
}
