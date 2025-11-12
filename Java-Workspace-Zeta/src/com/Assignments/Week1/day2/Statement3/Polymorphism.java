package com.Assignments.Week1.day2.Statement3;

import java.util.Arrays;
import java.util.List;

public class Polymorphism {
    public static void main(String[] args) {
        Order order = new Order();

        Product laptop = new Electronics("Laptop", 1000);
        Product shirt = new Clothing("Shirt", 100);
        Product apple = new Groceries("Apple", 10);

        // Overload
        order.addProduct(laptop);
        order.addProduct(shirt, 2);

        // Overload 3rd time
        List<Product> productList = Arrays.asList(
                new Groceries("Banana", 5),
                new Clothing("Jeans", 150),
                new Electronics("Smartphone", 800)
        );
        order.addProduct(productList);
        order.showOrderDetails();
    }
}
