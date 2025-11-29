package com.shivamsrivastav.designpatterns.behavioral.chain;

/**
 * Concrete Handler for Level 1 Support.
 *
 * @author Shivam Srivastav
 */
public class Level1SupportHandler extends SupportHandler {

    public Level1SupportHandler(int level) {
        this.level = level;
    }

    @Override
    protected void handleRequest(String message) {
        System.out.println("Level 1 Support: Handling request - " + message);
    }
}
