package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonsrp;

//Tightly coupled with printStatement() method
public class BankAccount {

    private String accountNumber;
    private double balance;

    // ... constructor, getters/setters
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount) {
        this.balance += amount;
        // Business logic for deposit
    }

    public void withdraw(double amount) {
        if (balance < amount) {
            // Check for negative balance also
            System.out.println("Insufficient funds!");
        }
        this.balance -= amount;
    }

    public void printStatement() {
        System.out.println("Statement for " + accountNumber + "Balance: " + balance);
    }
}
