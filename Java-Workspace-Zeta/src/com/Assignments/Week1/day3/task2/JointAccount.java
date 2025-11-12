package com.Assignments.Week1.day3.task2;

public class JointAccount {
    private int balance = 1000;
    private boolean neshaTurn = true;

    public synchronized void deposit(int amount) {
        try {
            while (!neshaTurn) {
                wait();
            }
            balance += amount;
            System.out.println("Nesha deposited $" + amount + ". Balance: $" + balance);
            Thread.sleep(1000); // simulate delay
            neshaTurn = false;
            notifyAll();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void withdraw(int amount) {
        try {
            while (neshaTurn) {
                wait();
            }
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Fedrick withdrew $" + amount + ". Balance: $" + balance);
            }
            else {
                System.out.println("Fedrick tried to withdraw $" + amount + " but insufficient balance.");
            }
            Thread.sleep(1000); // simulate delay
            neshaTurn = true;
            notifyAll();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
