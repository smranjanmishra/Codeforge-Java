package com.DaywiseCode.Week3.Day11.SolidPrinciples.slp;

public class FixedDepositAccount implements DepositAccount {
    @Override
    public void deposit(double amount) {
        System.out.println("Deposited in FD Account: " + amount);
    }
}
