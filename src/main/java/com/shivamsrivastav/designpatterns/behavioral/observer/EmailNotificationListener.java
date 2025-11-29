package com.shivamsrivastav.designpatterns.behavioral.observer;

import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

/**
 * Observer that listens for OrderPlacedEvent.
 * <p>
 * <b>Why this pattern?</b>
 * The Observer pattern defines a one-to-many dependency between objects so that
 * when one object changes state,
 * all its dependents are notified and updated automatically. Spring Events is a
 * classic implementation.
 * </p>
 *
 * @author Shivam Srivastav
 */
@Component
public class EmailNotificationListener implements ApplicationListener<OrderPlacedEvent> {

    @Override
    public void onApplicationEvent(OrderPlacedEvent event) {
        System.out.println("Received OrderPlacedEvent for Order ID: " + event.getOrderId());
        System.out.println("Sending confirmation email to user...");
    }
}
