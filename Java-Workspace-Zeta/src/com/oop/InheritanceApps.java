package com.oop;

public class InheritanceApps {
    private final int accountNumber;
    private double balance;

    public InheritanceApps(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("New balance : " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Now balance is : " + balance);
        }
        else {
            System.out.println("Insufficient balance");
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}
