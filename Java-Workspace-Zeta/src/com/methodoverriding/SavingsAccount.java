package com.methodoverriding;

public class SavingsAccount extends BankAccount{
    @Override
    public void accountType() {
        System.out.println("This is a Saving Account");
    }

    @Override
    public double getInterestRate() {
        return 4.5;
    }
}
