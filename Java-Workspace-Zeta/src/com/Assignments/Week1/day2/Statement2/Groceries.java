package com.Assignments.Week1.day2.Statement2;

public class Groceries extends Product {
    String expiryDate;
    double weight;

    public Groceries(int productId, String name, double price, int quantity, String expiryDate, double weight) {
        super(productId, name, price, quantity);
        this.expiryDate = expiryDate;
        this.weight = weight;
    }

    @Override
    void displayProductInfo() {
        super.displayProductInfo();
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Weight (kg): " + weight);
        System.out.println();
    }
}
