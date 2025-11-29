package com.shivamsrivastav.designpatterns.behavioral.template;

/**
 * Abstract Class defining the Template Method.
 * <p>
 * <b>Why this pattern?</b>
 * The Template Method pattern defines the skeleton of an algorithm in an
 * operation, deferring some steps to subclasses.
 * It lets subclasses redefine certain steps of an algorithm without changing
 * the algorithm's structure.
 * </p>
 *
 * @author Shivam Srivastav
 */
public abstract class OrderProcessor {

    public final void processOrder(boolean isGift) {
        doSelect();
        doPayment();
        if (isGift) {
            doGiftWrap();
        }
        doDelivery();
    }

    public abstract void doSelect();

    public abstract void doPayment();

    public void doGiftWrap() {
        System.out.println("Gift wrap successful.");
    }

    public abstract void doDelivery();
}
