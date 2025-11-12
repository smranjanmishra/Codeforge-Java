package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonocp;

public class InterestCalculator {
    public double calculateInterest(Object account) {

        if (account instanceof SavingsAccount) {
            SavingsAccount sa  = (SavingsAccount) account;
            return sa.getBalance() * 0.03; // Savings rate

        } else if(account instanceof FixedDepositAccount) {
            FixedDepositAccount fda = (FixedDepositAccount) account;
            return fda.getBalance() * 0.05; // Fixed deposit rate
        }
        return 0;
    }
}
