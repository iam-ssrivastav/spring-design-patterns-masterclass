package com.shivamsrivastav.designpatterns.structural.facade;

import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    public void shipOrder(String orderId) {
        System.out.println("Shipping Order " + orderId);
    }
}
