package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonlsp;

public class FixedDepositAccount extends Account {
    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited " + amount + "\n Current balance: " + balance);
    }

    @Override
    public void withdraw(double amount) throws UnsupportedOperationException {
        // Violates LSP: Subclass breaks the superclass contract
        throw new UnsupportedOperationException("Fixed Deposit Account does not allow direct withdrawal.");
    }
}
