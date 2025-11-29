package com.shivamsrivastav.designpatterns.behavioral.template;

/**
 * Concrete implementation of OrderProcessor for Store Orders.
 *
 * @author Shivam Srivastav
 */
public class StoreOrderProcessor extends OrderProcessor {

    @Override
    public void doSelect() {
        System.out.println("Customer chose the item from shelf.");
    }

    @Override
    public void doPayment() {
        System.out.println("Pays at counter through cash/POS.");
    }

    @Override
    public void doDelivery() {
        System.out.println("Item delivered to customer at counter.");
    }
}
