package com.oops.practice;

public class Main {
    public static void main(String[] args) {
        Pen pen = new Pen();
        pen.setName("Gel pen");
        System.out.println(pen.name);
        pen.setPrice(20);
        System.out.println(pen.price);
    }
}

class Pen {
    String name;
    int price;

    void setName(String newName) {
        name = newName;
    }

    void setPrice(int newPrice) {
        price = newPrice;
    }
}
