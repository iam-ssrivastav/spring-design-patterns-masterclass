package com.shivamsrivastav.designpatterns.behavioral.state;

/**
 * Concrete State: New Order.
 *
 * @author Shivam Srivastav
 */
public class NewOrderState implements OrderState {

    @Override
    public void next(OrderContext context) {
        context.setState(new PaidOrderState());
    }

    @Override
    public void prev(OrderContext context) {
        System.out.println("The order is in its root state.");
    }

    @Override
    public void printStatus() {
        System.out.println("Order Status: NEW. Waiting for payment.");
    }
}
