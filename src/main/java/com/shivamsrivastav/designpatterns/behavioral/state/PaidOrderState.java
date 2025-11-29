package com.shivamsrivastav.designpatterns.behavioral.state;

/**
 * Concrete State: Paid Order.
 *
 * @author Shivam Srivastav
 */
public class PaidOrderState implements OrderState {

    @Override
    public void next(OrderContext context) {
        context.setState(new ShippedOrderState());
    }

    @Override
    public void prev(OrderContext context) {
        context.setState(new NewOrderState());
    }

    @Override
    public void printStatus() {
        System.out.println("Order Status: PAID. Ready for shipping.");
    }
}
