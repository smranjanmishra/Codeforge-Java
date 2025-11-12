package com.Assignments.Week1.day2.Statement2;

public class Main {
    public static void main(String[] args) {
        // Product Section
        Electronics e1 = new Electronics(1, "Laptop", 75000, 5, 24, "Dell");
        Clothing c1 = new Clothing(2, "TShirt", 500, 20, "L", "Cotton");
        Groceries g1 = new Groceries(3, "Rice", 60, 100, "2026-01-10", 5.0);

        e1.displayProductInfo();
        c1.displayProductInfo();
        g1.displayProductInfo();

        // Employee Section
        Manager m1 = new Manager(101, "Ravi Kumar", 90000);
        Cashier cash1 = new Cashier(102, "Priya Singh", 40000);
        SalesPerson s1 = new SalesPerson(103, "Amit Verma", 30000);

        m1.displayEmployeeDetails();
        cash1.displayEmployeeDetails();
        s1.displayEmployeeDetails();
    }
}