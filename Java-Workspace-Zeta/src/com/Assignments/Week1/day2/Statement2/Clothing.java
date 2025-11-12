package com.Assignments.Week1.day2.Statement2;

public class Clothing extends Product {
    String size;
    String material;

    public Clothing(int productId, String name, double price, int quantity, String size, String material) {
        super(productId, name, price, quantity);
        this.size = size;
        this.material = material;
    }

    @Override
    void displayProductInfo() {
        super.displayProductInfo();
        System.out.println("Size: " + size);
        System.out.println("Material: " + material);
        System.out.println();
    }
}
