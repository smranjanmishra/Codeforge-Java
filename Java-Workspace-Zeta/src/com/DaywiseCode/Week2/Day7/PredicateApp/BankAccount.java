package com.DaywiseCode.Week2.Day7.PredicateApp;

public class BankAccount {
    private String accountNumber;
    private double balance;
    private String accountType; // eg) Savings, Current

    public BankAccount(String accountNumber, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType () {
        return accountType;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", accountType='" + accountType + '\'' +
                '}';
    }
}

