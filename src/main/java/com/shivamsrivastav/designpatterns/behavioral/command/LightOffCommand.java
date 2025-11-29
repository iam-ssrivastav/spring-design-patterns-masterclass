package com.shivamsrivastav.designpatterns.behavioral.command;

/**
 * Concrete Command to turn off the light.
 *
 * @author Shivam Srivastav
 */
public class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.off();
    }
}
