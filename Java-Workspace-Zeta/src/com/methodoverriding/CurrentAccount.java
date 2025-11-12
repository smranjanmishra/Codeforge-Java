package com.methodoverriding;

public class CurrentAccount extends BankAccount{

    @Override
    public void accountType() {
        System.out.println("This is a Current Account");
    }

    public double getInterestRate() {
        return 0.0;
    }
}
