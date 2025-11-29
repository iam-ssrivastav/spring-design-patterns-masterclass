package com.shivamsrivastav.designpatterns.creational.abstractfactory;

/**
 * Concrete Factory for Light Theme.
 *
 * @author Shivam Srivastav
 */
public class LightThemeFactory implements UIFactory {

    @Override
    public Button createButton() {
        return new LightButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new LightCheckbox();
    }
}

class LightButton implements Button {
    @Override
    public void paint() {
        System.out.println("Rendering Light Theme Button");
    }
}

class LightCheckbox implements Checkbox {
    @Override
    public void paint() {
        System.out.println("Rendering Light Theme Checkbox");
    }
}
