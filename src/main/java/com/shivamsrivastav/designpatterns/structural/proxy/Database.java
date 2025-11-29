package com.shivamsrivastav.designpatterns.structural.proxy;

/**
 * Subject Interface for Proxy Pattern.
 * <p>
 * <b>Why this pattern?</b>
 * The Proxy pattern provides a surrogate or placeholder for another object to
 * control access to it.
 * This is useful for lazy initialization, access control, logging, etc.
 * </p>
 *
 * @author Shivam Srivastav
 */
public interface Database {
    void connect();
}
