package com.DaywiseCode.Week1.Day3;

public class CurrentAccount extends BankAccount{
    @Override
    public void accountType(){
        System.out.println("This is a Current Account");
    }

    @Override
    public double getInterestRate(){
        return 0; // no interset for current accounts
    }
}
