package com.shivamsrivastav.designpatterns.behavioral.template;

/**
 * Concrete implementation of OrderProcessor for Online Orders.
 *
 * @author Shivam Srivastav
 */
public class OnlineOrderProcessor extends OrderProcessor {

    @Override
    public void doSelect() {
        System.out.println("Item added to online shopping cart.");
    }

    @Override
    public void doPayment() {
        System.out.println("Online Payment through Netbanking/Card.");
    }

    @Override
    public void doDelivery() {
        System.out.println("Ship the item through post to delivery address.");
    }
}
