package com.shivamsrivastav.designpatterns.creational.factory;

/**
 * Concrete implementation of Notification for Email.
 *
 * @author Shivam Srivastav
 */
public class EmailNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an Email Notification...");
    }
}
