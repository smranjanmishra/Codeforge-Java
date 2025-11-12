package com.DaywiseCode.Week3.Day11.SolidPrinciples.ocp;

public class FixedDepositAccount implements InterestBearingAccount {
    private double balance;

    public FixedDepositAccount(double balance) {
        this.balance = balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Overriding the abstract methods of InterestBearingAccount interface

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public double calculateInterest() {
        return balance * 0.05; // Savings rate logic
    }
}
