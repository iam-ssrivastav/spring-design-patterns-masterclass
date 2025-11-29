package com.shivamsrivastav.designpatterns.creational.abstractfactory;

/**
 * Abstract Factory Interface.
 * <p>
 * <b>Why this pattern?</b>
 * The Abstract Factory pattern is used to create families of related or
 * dependent objects without specifying their concrete classes.
 * It ensures that the client code works with products from the same family
 * (e.g., Light Theme Button with Light Theme Checkbox).
 * </p>
 *
 * @author Shivam Srivastav
 */
public interface UIFactory {
    Button createButton();

    Checkbox createCheckbox();
}
