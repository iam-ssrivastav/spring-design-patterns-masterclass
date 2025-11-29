package com.shivamsrivastav.designpatterns.behavioral.command;

/**
 * Command Interface.
 * <p>
 * <b>Why this pattern?</b>
 * The Command pattern encapsulates a request as an object, thereby letting you
 * parameterize clients with different requests,
 * queue or log requests, and support undoable operations.
 * </p>
 *
 * @author Shivam Srivastav
 */
public interface Command {
    void execute();
}
