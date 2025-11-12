package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonocp;

public class MainNonOcp {
    public static void main(String[] args) {

        InterestCalculator interestCalculator = new InterestCalculator();
        double interestSacnt = interestCalculator.calculateInterest(new SavingsAccount(10000.00));
        double interestFdAcnt = interestCalculator.calculateInterest(new FixedDepositAccount(20000.00));

        System.out.println("Savings Account Interest = " + interestSacnt);
        System.out.println("FixedDeposit Account Interest = " + interestFdAcnt);
    }
}
