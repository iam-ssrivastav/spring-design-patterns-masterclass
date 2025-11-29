package com.shivamsrivastav.designpatterns.behavioral.state;

/**
 * State Interface.
 * <p>
 * <b>Why this pattern?</b>
 * The State pattern allows an object to alter its behavior when its internal
 * state changes.
 * The object will appear to change its class.
 * </p>
 *
 * @author Shivam Srivastav
 */
public interface OrderState {
    void next(OrderContext context);

    void prev(OrderContext context);

    void printStatus();
}
