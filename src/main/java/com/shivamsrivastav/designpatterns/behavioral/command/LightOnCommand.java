package com.shivamsrivastav.designpatterns.behavioral.command;

/**
 * Concrete Command to turn on the light.
 *
 * @author Shivam Srivastav
 */
public class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }
}
