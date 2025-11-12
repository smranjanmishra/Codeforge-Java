package com.DaywiseCode.Week3.Day10.YAGNI;


public interface IBankAccount {

    String getAccountNumber();
    double getBalance();
    void deposit(double amount);
    void withdraw(double amount);

    // maybe a getIntersetRate() is added, even if not all account have interest;
    double getInterestRate();

}