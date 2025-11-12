package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonsrp;


public class MainNonSrp {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount("MBNK569832", 100000.00);
        bankAccount.deposit(50000.00);
        bankAccount.withdraw(2000.00);
        bankAccount.printStatement();
    }
}
