package com.methodoverriding;

public class BankAccount {
    public void accountType() {
        System.out.println("This is a generic bank account");
    }

    public double getInterestRate() {
        return 0.0;
    }
}
