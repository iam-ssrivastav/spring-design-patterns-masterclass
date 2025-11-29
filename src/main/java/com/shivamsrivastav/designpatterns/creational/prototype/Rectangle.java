package com.shivamsrivastav.designpatterns.creational.prototype;

/**
 * Concrete Prototype: Rectangle.
 *
 * @author Shivam Srivastav
 */
public class Rectangle extends Shape {

    public Rectangle() {
        type = "Rectangle";
    }

    @Override
    public void draw() {
        System.out.println("Inside Rectangle::draw() method.");
    }
}
