package com.DaywiseCode.Week1.Day3;

public class SavingsAccount extends BankAccount{
    @Override
    public void accountType(){
        System.out.println("This is a Savings Account");
    }

    @Override
    public double getInterestRate(){
        return 2.5; // interset for savings accounts
    }
}
