package com.DaywiseCode.Week2.Day9;

public class Customer {
    int id;
    String name;
    float billAmount;
    static int tollFreeNumber = 12345657;

    static {
        System.out.println("This is a static block");
    }
    {
        System.out.println("This is a non-static block");
    }

    public Customer(int id, String name, float billAmount) {
        this.id = id;
        this.name = name;
        this.billAmount = billAmount;
        System.out.println("This is a Constructor");
    }

    public void showDetails() {
        System.out.println(this.id + "\t" + this.name + "\t" + this.billAmount);
    }
}
