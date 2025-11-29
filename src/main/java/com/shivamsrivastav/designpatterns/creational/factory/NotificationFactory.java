package com.shivamsrivastav.designpatterns.creational.factory;

import org.springframework.stereotype.Component;

/**
 * Factory Class to create Notification instances.
 * <p>
 * <b>Why this pattern?</b>
 * The Factory Method Pattern defines an interface for creating an object,
 * but lets subclasses alter the type of objects that will be created.
 * It decouples the client code from the concrete classes (Email/SMS
 * Notification), making the system extensible.
 * </p>
 *
 * @author Shivam Srivastav
 */
@Component
public class NotificationFactory {

    public Notification createNotification(String channel) {
        if (channel == null || channel.isEmpty()) {
            return null;
        }
        switch (channel.toUpperCase()) {
            case "SMS":
                return new SMSNotification();
            case "EMAIL":
                return new EmailNotification();
            default:
                throw new IllegalArgumentException("Unknown channel " + channel);
        }
    }
}
