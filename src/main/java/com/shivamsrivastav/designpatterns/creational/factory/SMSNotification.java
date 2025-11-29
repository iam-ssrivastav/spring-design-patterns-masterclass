package com.shivamsrivastav.designpatterns.creational.factory;

/**
 * Concrete implementation of Notification for SMS.
 *
 * @author Shivam Srivastav
 */
public class SMSNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an SMS Notification...");
    }
}
