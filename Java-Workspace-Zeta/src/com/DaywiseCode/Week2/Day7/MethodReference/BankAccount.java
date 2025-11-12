package com.DaywiseCode.Week2.Day7.MethodReference;

public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit() {
        balance += 1000;
        System.out.println(accountHolder + " deposited 1000. Balance: " + balance);
    }

    public void withdraw() {
        if(balance >= 500) {
            balance -= 500;
            System.out.println(accountHolder + " withdrew 500. Balance: " + balance);
        } else {
            System.out.println(accountHolder + " has insufficient funds!");
        }
    }

    // Instance method to print account holder
    public void printAccountHolder() {
        System.out.println("Account Holder: " + accountHolder);
    }

    public static void bankGreeting() {
        System.out.println("Welcome to XYZ Bank");
    }
}
