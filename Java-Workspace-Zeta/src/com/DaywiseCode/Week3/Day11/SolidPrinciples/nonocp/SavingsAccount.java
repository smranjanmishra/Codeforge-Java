package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonocp;

public class SavingsAccount {

    private double balance;

    public SavingsAccount(double balance) {
        this.balance = balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public double calculateInterest() {
        return balance * 0.03; // Savings rate logic
    }
}
