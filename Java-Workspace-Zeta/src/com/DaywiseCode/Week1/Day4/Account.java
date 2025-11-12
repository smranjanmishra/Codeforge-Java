package com.DaywiseCode.Week1.Day4;

public class Account {
    int accountNumber;
    float balance ;

    public Account(int accountNumber, float balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public float getBalance() {
        return balance;
    }

}
