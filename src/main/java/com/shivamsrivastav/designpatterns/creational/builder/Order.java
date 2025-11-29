package com.shivamsrivastav.designpatterns.creational.builder;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

/**
 * Builder Pattern Implementation.
 * <p>
 * <b>Why this pattern?</b>
 * The Builder Pattern separates the construction of a complex object from its
 * representation.
 * It is particularly useful when an object has many optional parameters,
 * avoiding the "telescoping constructor" problem.
 * </p>
 *
 * @author Shivam Srivastav
 */
@Builder
@ToString
@Getter
public class Order {
    private String orderId;
    private String productName;
    private int quantity;
    private double price;
    private String shippingAddress;
    private boolean isGift;
}
