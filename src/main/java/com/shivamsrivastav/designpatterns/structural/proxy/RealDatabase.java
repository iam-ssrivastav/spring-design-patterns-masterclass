package com.shivamsrivastav.designpatterns.structural.proxy;

/**
 * Real Subject.
 *
 * @author Shivam Srivastav
 */
public class RealDatabase implements Database {

    private String dbName;

    public RealDatabase(String dbName) {
        this.dbName = dbName;
        loadFromDisk(dbName);
    }

    private void loadFromDisk(String dbName) {
        System.out.println("Loading database " + dbName + " from disk...");
        // Simulate heavy operation
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void connect() {
        System.out.println("Connected to " + dbName);
    }
}
