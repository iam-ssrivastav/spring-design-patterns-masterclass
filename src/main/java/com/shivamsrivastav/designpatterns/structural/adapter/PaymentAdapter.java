package com.shivamsrivastav.designpatterns.structural.adapter;

/**
 * Adapter to make LegacyPaymentGateway compatible with PaymentProcessor.
 * <p>
 * <b>Why this pattern?</b>
 * The Adapter pattern allows objects with incompatible interfaces to
 * collaborate.
 * It acts as a wrapper, translating calls from the client interface to the
 * adaptee's interface.
 * </p>
 *
 * @author Shivam Srivastav
 */
public class PaymentAdapter implements PaymentProcessor {

    private final LegacyPaymentGateway legacyPaymentGateway;

    public PaymentAdapter(LegacyPaymentGateway legacyPaymentGateway) {
        this.legacyPaymentGateway = legacyPaymentGateway;
    }

    @Override
    public void processPayment(double amount) {
        // Adapting the method call
        legacyPaymentGateway.makePayment(amount);
    }
}
