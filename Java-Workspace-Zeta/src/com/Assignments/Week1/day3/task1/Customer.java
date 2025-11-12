package com.Assignments.Week1.day3.task1;

public class Customer extends Thread {
    private String name;
    private Hotel hotel;

    public Customer(String name, Hotel hotel) {
        this.name = name;
        this.hotel = hotel;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            hotel.checkIn(name);
        }
    }
}
