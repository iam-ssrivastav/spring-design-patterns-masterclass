package com.shivamsrivastav.designpatterns.behavioral.chain;

/**
 * Handler Interface for Chain of Responsibility.
 * <p>
 * <b>Why this pattern?</b>
 * The Chain of Responsibility pattern passes a request along a chain of
 * handlers.
 * Upon receiving a request, each handler decides either to process the request
 * or to pass it to the next handler in the chain.
 * </p>
 *
 * @author Shivam Srivastav
 */
public abstract class SupportHandler {

    public static int LEVEL_ONE = 1;
    public static int LEVEL_TWO = 2;
    public static int LEVEL_THREE = 3;

    protected int level;
    protected SupportHandler nextHandler;

    public void setNextHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public void receiveRequest(int level, String message) {
        if (this.level <= level) {
            handleRequest(message);
        }
        if (nextHandler != null) {
            nextHandler.receiveRequest(level, message);
        }
    }

    abstract protected void handleRequest(String message);
}
