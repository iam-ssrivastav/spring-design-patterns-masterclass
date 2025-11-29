package com.shivamsrivastav.designpatterns.structural.decorator;

/**
 * Concrete Component for Decorator Pattern.
 *
 * @author Shivam Srivastav
 */
public class BasicNotifier implements MessageNotifier {
    @Override
    public void send(String message) {
        System.out.println("Sending message: " + message);
    }
}
