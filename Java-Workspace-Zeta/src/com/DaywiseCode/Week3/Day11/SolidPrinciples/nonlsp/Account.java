package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonlsp;

public abstract class Account {
    double balance;
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount) throws UnsupportedOperationException;
}