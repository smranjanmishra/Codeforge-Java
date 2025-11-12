package com.multithreading;

public class Department extends Thread {
    String name;
    Department(String name) {
        this.name = name;
    }

    public void run() {
        for (int counter=1; counter<=5; counter++) {
            System.out.println("Department -"  + name + " Task is - " +counter);
            try {
                Thread.sleep(500); // waiting for half second
            }
            catch (InterruptedException e) {
                e.printStackTrace(); // root cause of an exception
            }
        }
    }
}
