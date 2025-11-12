package com.DaywiseCode.Week3.Day10.YAGNI;


public class CheckingAccount implements IBankAccount {

    private final String accountNumber;
    private double balance;

    public CheckingAccount(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    @Override
    public String getAccountNumber() {
        return accountNumber;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount;
    }

    // extra method for future account type;
    // not applicable for checking account, will never be used.
    @Override
    public double getInterestRate() {
        return 2;
    }
}

