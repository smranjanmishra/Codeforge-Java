package com.abstraction.AbstractClasses;

public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount = new SavingsAccount(101, 5000, 5);
        bankAccount.getAccountNumber();
        bankAccount.getBalance();
    }
}
