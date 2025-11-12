package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonocp;

public class FixedDepositAccount {
    private double balance;

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public FixedDepositAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public double calculateInterest() {
        return balance * 0.05; // Fixed Deposit rate logic
    }
}
