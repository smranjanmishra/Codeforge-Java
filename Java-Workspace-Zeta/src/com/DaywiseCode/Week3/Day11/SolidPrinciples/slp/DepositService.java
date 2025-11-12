package com.DaywiseCode.Week3.Day11.SolidPrinciples.slp;

public class DepositService {

    public DepositService(DepositAccount savingsAccount) {
        System.out.println("Account has created..!");
    }

    public void processInitialDeposit(DepositAccount account, double amount) {
        account.deposit(amount);
    }
}
