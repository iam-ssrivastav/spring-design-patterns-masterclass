package com.shivamsrivastav.designpatterns.structural.decorator;

/**
 * Base Decorator class.
 *
 * @author Shivam Srivastav
 */
public abstract class NotifierDecorator implements MessageNotifier {
    protected MessageNotifier wrappedNotifier;

    public NotifierDecorator(MessageNotifier notifier) {
        this.wrappedNotifier = notifier;
    }

    @Override
    public void send(String message) {
        wrappedNotifier.send(message);
    }
}
