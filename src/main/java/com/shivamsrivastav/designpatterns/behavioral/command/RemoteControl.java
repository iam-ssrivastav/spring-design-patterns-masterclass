package com.shivamsrivastav.designpatterns.behavioral.command;

/**
 * Invoker: RemoteControl.
 *
 * @author Shivam Srivastav
 */
public class RemoteControl {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
    }
}
