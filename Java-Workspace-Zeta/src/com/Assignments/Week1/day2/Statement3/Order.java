package com.Assignments.Week1.day2.Statement3;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
        System.out.println("Added product: " + p);
    }

    public void addProduct(Product p, int quantity) {
        for (int i = 0; i < quantity; i++) {
            products.add(p);
        }
        System.out.println("Added product: " + p + " x" + quantity);
    }

    // Add a list of products
    public void addProduct(List<Product> productList) {
        products.addAll(productList);
        System.out.println("Added product list: " + productList.size() + " items");
    }

    public void showOrderDetails() {
        System.out.println("\nOrder Summary:");
        double total = 0;
        double discount = 0;

        for (Product p : products) {
            double d = p.calculateDiscount();
            discount += d;
            total += p.price;
            System.out.println(p + " | Discount: $" + String.format("%.2f", d));
        }

        System.out.println("Total price before discount: " + String.format("%.2f", total));
        System.out.println("Total discount: " + String.format("%.2f", discount));
        System.out.println("Final price after discount: " + String.format("%.2f", (total - discount)));
    }
}
