package com.DaywiseCode.Week3.Day11.SolidPrinciples.srp;

public class BankAccountSrp {
    private String accountNumber;
    private double balance;

    public BankAccountSrp(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        // Single responsibility: Handle account balance update logic
        this.balance += amount;
        System.out.println("Deposited " + amount + "to account " + accountNumber);
    }
}
