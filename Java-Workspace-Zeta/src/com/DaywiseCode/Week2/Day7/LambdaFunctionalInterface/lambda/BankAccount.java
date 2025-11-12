package com.DaywiseCode.Week2.Day7.LambdaFunctionalInterface.lambda;

public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {
        balance += amount;
        System.out.println(accountHolder + " deposited " + amount + ". Current balance is " + balance);
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(accountHolder + " withdrew " + amount  + ". Current balance is " + balance);
        } else {
            System.out.println(accountHolder + "Insufficient funds for withdrawal of " + amount);
        }
    }
}