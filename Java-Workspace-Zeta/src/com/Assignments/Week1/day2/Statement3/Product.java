package com.Assignments.Week1.day2.Statement3;

public class Product {
    String name;
    double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double calculateDiscount() {
        return 0;
    }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}
