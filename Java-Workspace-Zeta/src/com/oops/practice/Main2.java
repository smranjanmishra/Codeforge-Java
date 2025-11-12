package com.oops.practice;

public class Main2 {
    public static void main(String[] args) {
        Vechile vechile = new Vechile();
        vechile.setName("Honda City");
        System.out.println(vechile.name);
        vechile.setPrice(1800000);
        System.out.println(vechile.price);
        vechile.setType("Car");
        System.out.println(vechile.type);
    }
}

class Vechile {
    String name;
    int price;
    String type;

    void setName(String newName) {
        name = newName;
    }

    void setPrice(int newPrice) {
        price = newPrice;
    }

    void setType(String newType) {
        type = newType;
    }
}