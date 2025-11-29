package com.shivamsrivastav.designpatterns.behavioral.chain;

/**
 * Concrete Handler for Level 2 Support.
 *
 * @author Shivam Srivastav
 */
public class Level2SupportHandler extends SupportHandler {

    public Level2SupportHandler(int level) {
        this.level = level;
    }

    @Override
    protected void handleRequest(String message) {
        System.out.println("Level 2 Support: Handling request - " + message);
    }
}
