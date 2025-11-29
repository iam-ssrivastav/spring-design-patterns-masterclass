package com.shivamsrivastav.designpatterns.controller;

import com.shivamsrivastav.designpatterns.behavioral.observer.OrderPlacedEvent;
import com.shivamsrivastav.designpatterns.behavioral.state.OrderContext;
import com.shivamsrivastav.designpatterns.behavioral.strategy.CheckoutService;
import com.shivamsrivastav.designpatterns.behavioral.strategy.CreditCardStrategy;
import com.shivamsrivastav.designpatterns.behavioral.strategy.PayPalStrategy;
import com.shivamsrivastav.designpatterns.creational.builder.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller to expose Design Patterns via REST API.
 * <p>
 * <b>Why this pattern?</b>
 * This controller demonstrates the real-world usage of:
 * <ul>
 * <li><b>Builder Pattern</b>: To construct complex Order objects.</li>
 * <li><b>Strategy Pattern</b>: To switch between payment methods
 * dynamically.</li>
 * <li><b>Observer Pattern</b>: To publish events when an order is placed.</li>
 * <li><b>State Pattern</b>: To track and transition order states.</li>
 * </ul>
 * </p>
 *
 * @author Shivam Srivastav
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final CheckoutService checkoutService;
    private final ApplicationEventPublisher eventPublisher;

    @PostMapping
    public String createOrder(@RequestParam String productName, @RequestParam double price) {
        // Builder Pattern
        Order order = Order.builder()
                .orderId("ORD-" + System.currentTimeMillis())
                .productName(productName)
                .price(price)
                .quantity(1)
                .shippingAddress("123 API St")
                .build();

        // Observer Pattern
        eventPublisher.publishEvent(new OrderPlacedEvent(this, order.getOrderId()));

        return "Order created: " + order;
    }

    @PostMapping("/{id}/pay")
    public String payOrder(@PathVariable String id, @RequestParam String method, @RequestParam double amount) {
        // Strategy Pattern
        if ("paypal".equalsIgnoreCase(method)) {
            checkoutService.processOrder(amount, new PayPalStrategy("user@example.com", "pass"));
        } else {
            checkoutService.processOrder(amount,
                    new CreditCardStrategy("John Doe", "1234567890123456", "123", "12/25"));
        }
        return "Payment processed for order " + id + " using " + method;
    }

    @GetMapping("/{id}/status")
    public List<String> getOrderStatus(@PathVariable String id) {
        // State Pattern (Simulation)
        OrderContext context = new OrderContext();
        List<String> statusLog = new ArrayList<>();

        statusLog.add("Initial State: " + context.getState().getClass().getSimpleName());

        context.nextState();
        statusLog.add("After 1st Transition: " + context.getState().getClass().getSimpleName());

        context.nextState();
        statusLog.add("After 2nd Transition: " + context.getState().getClass().getSimpleName());

        return statusLog;
    }
}
