package com.DaywiseCode.Week2.Day9.test;

public class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {

        if (id <= 0) throw new IllegalArgumentException("Invalid Id");
        if(name == null || name.isEmpty()) throw new IllegalArgumentException("Name can not be empty");
        if (price < 0) throw new IllegalArgumentException("Price can not be negative");
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

}
