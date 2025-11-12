package com.abstraction.AbstractClasses;

public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(int accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ", Remaining balance: " + getBalance());
        }
        else {
            System.out.println("Insufficient funds!");
        }
    }

    @Override
    public void displayAccountType() {
        System.out.println("Account type: Savings Account");
    }

    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        balance += interest; // Update balance with interest
        System.out.println("Interest of " + interest + " added. New balance: " + getBalance());
    }
}