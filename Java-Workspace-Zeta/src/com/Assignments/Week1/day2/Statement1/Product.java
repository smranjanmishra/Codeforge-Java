package com.Assignments.Week1.day2.Statement1;

public class Product {
    int productId;
    String name;
    double price;
    int quantity;

    Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    void addStock(int amount) {
        quantity += amount;
    }

    void reduceStock(int amount) {
        if (amount <= quantity) {
            quantity -= amount;
        }
        else {
            System.out.println("Not enough stock to reduce for product: " + name);
        }
    }

    void displayProductInfo() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: ₹" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println();
    }
}
