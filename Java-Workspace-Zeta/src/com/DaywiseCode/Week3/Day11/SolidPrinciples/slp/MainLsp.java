package com.DaywiseCode.Week3.Day11.SolidPrinciples.slp;

public class MainLsp {
    public static void main(String[] args) {
        SavingsAccount savingsAccount = new SavingsAccount();
        FixedDepositAccount fixedDepositAccount = new FixedDepositAccount();
        DepositService depositSavingsAccount = new DepositService(savingsAccount);
        System.out.println("Savings Bank Account");
        DepositService depositFixedDepositAccount = new DepositService(fixedDepositAccount);
        System.out.println("Fixed Deposit Account");
    }
}
