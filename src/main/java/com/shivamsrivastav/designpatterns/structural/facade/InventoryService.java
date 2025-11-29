package com.shivamsrivastav.designpatterns.structural.facade;

import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    public boolean checkStock(String productId) {
        System.out.println("Checking stock for " + productId);
        return true;
    }
}
