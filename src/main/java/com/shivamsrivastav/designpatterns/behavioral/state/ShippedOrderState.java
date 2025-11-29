package com.shivamsrivastav.designpatterns.behavioral.state;

/**
 * Concrete State: Shipped Order.
 *
 * @author Shivam Srivastav
 */
public class ShippedOrderState implements OrderState {

    @Override
    public void next(OrderContext context) {
        System.out.println("This order is already shipped.");
    }

    @Override
    public void prev(OrderContext context) {
        context.setState(new PaidOrderState());
    }

    @Override
    public void printStatus() {
        System.out.println("Order Status: SHIPPED.");
    }
}
