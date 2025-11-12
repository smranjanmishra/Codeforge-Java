package com.Assignments.Week1.day3.task1;

public class Hotel {
    private boolean customerTurn = true;

    public synchronized void checkIn(String customerName) {
        try {
            while (!customerTurn) {
                wait();
            }
            System.out.println(customerName + " is checking in.");
            Thread.sleep(1000);
            customerTurn = false;
            notifyAll();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void roomService() {
        try {
            while (customerTurn) {
                wait();
            }
            System.out.println("Hotel is providing room service.");
            Thread.sleep(1000);
            customerTurn = true;
            notifyAll();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
