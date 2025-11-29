package com.shivamsrivastav.designpatterns.creational.singleton;

import org.springframework.stereotype.Service;

/**
 * Singleton Pattern Implementation.
 * <p>
 * <b>Why this pattern?</b>
 * The Singleton pattern ensures that a class has only one instance and provides
 * a global point of access to it.
 * In Spring Boot, beans are Singletons by default, which is efficient for
 * stateless services like logging.
 * </p>
 *
 * @author Shivam Srivastav
 */
@Service
public class LoggerService {

    public LoggerService() {
        System.out.println("LoggerService initialized (Singleton instance created)");
    }

    public void log(String message) {
        System.out.println("[LOG]: " + message);
    }
}
