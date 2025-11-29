package com.shivamsrivastav.designpatterns.behavioral.command;

/**
 * Receiver: Light.
 *
 * @author Shivam Srivastav
 */
public class Light {
    public void on() {
        System.out.println("Light is ON");
    }

    public void off() {
        System.out.println("Light is OFF");
    }
}
