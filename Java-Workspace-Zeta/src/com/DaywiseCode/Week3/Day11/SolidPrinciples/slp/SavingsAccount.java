package com.DaywiseCode.Week3.Day11.SolidPrinciples.slp;

public class SavingsAccount implements DepositAccount, WithdrawableAccount {

    public void deposit(double amount) {
        System.out.println("Deposited: " + amount);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdrew: " + amount);
    }
}
