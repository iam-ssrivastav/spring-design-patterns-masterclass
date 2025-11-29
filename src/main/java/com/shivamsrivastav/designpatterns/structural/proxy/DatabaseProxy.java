package com.shivamsrivastav.designpatterns.structural.proxy;

/**
 * Proxy Class.
 *
 * @author Shivam Srivastav
 */
public class DatabaseProxy implements Database {

    private RealDatabase realDatabase;
    private String dbName;
    private String role;

    public DatabaseProxy(String dbName, String role) {
        this.dbName = dbName;
        this.role = role;
    }

    @Override
    public void connect() {
        if ("ADMIN".equalsIgnoreCase(role)) {
            if (realDatabase == null) {
                realDatabase = new RealDatabase(dbName);
            }
            realDatabase.connect();
        } else {
            System.out.println("Access Denied. User role '" + role + "' does not have permission to connect.");
        }
    }
}
