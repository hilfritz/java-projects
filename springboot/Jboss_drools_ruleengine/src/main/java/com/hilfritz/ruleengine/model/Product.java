package com.hilfritz.ruleengine.model;

public class Product {
    private String name;
    private float price;
    private float discount;

    public Product(String name, float price, float discount) {
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public float getDiscount() {
        return discount;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
