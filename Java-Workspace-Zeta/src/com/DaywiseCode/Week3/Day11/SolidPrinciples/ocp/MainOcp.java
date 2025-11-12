package com.DaywiseCode.Week3.Day11.SolidPrinciples.ocp;

public class MainOcp {
    // Presentation layer
    public static void main(String[] args) {

        // Resembles DAO layer
        SavingsAccount savingsAccount = new SavingsAccount(250000.00);
        FixedDepositAccount fixedDepositAccount = new FixedDepositAccount(10000.00);

        // Resembles Service layer - Open Principle
        MonthlyInterestProcessor monthlyInterestProcessor = new MonthlyInterestProcessor();

        monthlyInterestProcessor.processInterest(savingsAccount);
        monthlyInterestProcessor.processInterest(fixedDepositAccount);
    }
}
