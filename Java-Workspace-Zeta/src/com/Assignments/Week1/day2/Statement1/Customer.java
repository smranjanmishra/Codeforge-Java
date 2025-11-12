package com.Assignments.Week1.day2.Statement1;

public class Customer {
    int customerId;
    String name;
    String email;

    Customer(int customerId, String name, String email) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
    }

    void displayCustomerInfo() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println();
    }
}
