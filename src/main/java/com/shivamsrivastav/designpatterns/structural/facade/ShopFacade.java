package com.shivamsrivastav.designpatterns.structural.facade;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Facade Pattern Implementation.
 * <p>
 * <b>Why this pattern?</b>
 * The Facade pattern provides a simplified interface to a library, a framework,
 * or any other complex set of classes.
 * It hides the complexity of the subsystem (Inventory, Payment, Shipping) from
 * the client.
 * </p>
 *
 * @author Shivam Srivastav
 */
@Component
public class ShopFacade {

    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final ShippingService shippingService;

    @Autowired
    public ShopFacade(InventoryService inventoryService, PaymentService paymentService,
            ShippingService shippingService) {
        this.inventoryService = inventoryService;
        this.paymentService = paymentService;
        this.shippingService = shippingService;
    }

    public void placeOrder(String productId, String orderId) {
        if (inventoryService.checkStock(productId)) {
            if (paymentService.processPayment(orderId)) {
                shippingService.shipOrder(orderId);
                System.out.println("Order placed successfully!");
            }
        }
    }
}
