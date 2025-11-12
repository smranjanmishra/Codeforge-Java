package com.Assignments.Week1.day2.Statement1;

public class Main {
    public static void main(String[] args) {

        // Creating Product objects
        Product p1 = new Product(101, "Laptop", 75000.00, 10);
        Product p2 = new Product(102, "Smartphone", 25000.00, 20);

        // Updating stock
        p1.addStock(5);
        p2.reduceStock(3);

        // Display Product Info
        p1.displayProductInfo();
        p2.displayProductInfo();

        // Creating Customer object
        Customer c1 = new Customer(201, "Soumya Mishra", "soumya@gmail.com");

        // Display Customer Info
        c1.displayCustomerInfo();
    }
}