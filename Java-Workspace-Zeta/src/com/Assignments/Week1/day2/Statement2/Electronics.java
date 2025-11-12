package com.Assignments.Week1.day2.Statement2;

public class Electronics extends Product {
    int warrantyPeriod;
    String brand;

    // Constructor
    public Electronics(int productId, String name, double price, int quantity, int warrantyPeriod, String brand) {
        super(productId, name, price, quantity);
        this.warrantyPeriod = warrantyPeriod;
        this.brand = brand;
    }

    @Override
    void displayProductInfo() {
        super.displayProductInfo();
        System.out.println("Brand: " + brand);
        System.out.println("Warranty (months): " + warrantyPeriod);
        System.out.println();
    }
}
