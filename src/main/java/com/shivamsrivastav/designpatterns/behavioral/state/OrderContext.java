package com.shivamsrivastav.designpatterns.behavioral.state;

/**
 * Context Class.
 *
 * @author Shivam Srivastav
 */
public class OrderContext {
    private OrderState state;

    public OrderContext() {
        // Initial state
        state = new NewOrderState();
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public OrderState getState() {
        return state;
    }

    public void nextState() {
        state.next(this);
    }

    public void previousState() {
        state.prev(this);
    }

    public void printStatus() {
        state.printStatus();
    }
}
