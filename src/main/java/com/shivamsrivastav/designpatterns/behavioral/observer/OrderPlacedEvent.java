package com.shivamsrivastav.designpatterns.behavioral.observer;

import org.springframework.context.ApplicationEvent;

/**
 * Custom Spring Event for Observer Pattern.
 *
 * @author Shivam Srivastav
 */
public class OrderPlacedEvent extends ApplicationEvent {
    private String orderId;

    public OrderPlacedEvent(Object source, String orderId) {
        super(source);
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }
}
