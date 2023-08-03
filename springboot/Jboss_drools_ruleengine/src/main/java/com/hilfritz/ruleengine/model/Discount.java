package com.hilfritz.ruleengine.model;

public class Discount {
    private float dicountPercent = 0;

    public Discount(float dicountPercent) {
        this.dicountPercent = dicountPercent;
    }

    public float getDicountPercent() {
        return dicountPercent;
    }

    public void setDicountPercent(float dicountPercent) {
        this.dicountPercent = dicountPercent;
    }
}
