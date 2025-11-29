package com.shivamsrivastav.designpatterns.structural.decorator;

/**
 * Concrete Decorator adding functionality.
 * <p>
 * <b>Why this pattern?</b>
 * The Decorator pattern allows behavior to be added to an individual object,
 * dynamically, without affecting the behavior of other objects from the same
 * class.
 * It is a flexible alternative to subclassing for extending functionality.
 * </p>
 *
 * @author Shivam Srivastav
 */
public class UrgentMessageDecorator extends NotifierDecorator {

    public UrgentMessageDecorator(MessageNotifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("!!! URGENT: Please read immediately !!!");
    }
}
