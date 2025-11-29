package com.shivamsrivastav.designpatterns.creational.abstractfactory;

/**
 * Concrete Factory for Dark Theme.
 *
 * @author Shivam Srivastav
 */
public class DarkThemeFactory implements UIFactory {

    @Override
    public Button createButton() {
        return new DarkButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new DarkCheckbox();
    }
}

class DarkButton implements Button {
    @Override
    public void paint() {
        System.out.println("Rendering Dark Theme Button");
    }
}

class DarkCheckbox implements Checkbox {
    @Override
    public void paint() {
        System.out.println("Rendering Dark Theme Checkbox");
    }
}
