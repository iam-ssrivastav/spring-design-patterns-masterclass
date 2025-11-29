package com.shivamsrivastav.designpatterns.creational.prototype;

/**
 * Prototype Interface.
 * <p>
 * <b>Why this pattern?</b>
 * The Prototype pattern is used when creating a new instance of an object is
 * expensive or complex.
 * Instead of creating a new object from scratch, we clone an existing object
 * (the prototype).
 * </p>
 *
 * @author Shivam Srivastav
 */
public abstract class Shape implements Cloneable {
    private String id;
    protected String type;

    public abstract void draw();

    public String getType() {
        return type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public Object clone() {
        Object clone = null;
        try {
            clone = super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        return clone;
    }
}
