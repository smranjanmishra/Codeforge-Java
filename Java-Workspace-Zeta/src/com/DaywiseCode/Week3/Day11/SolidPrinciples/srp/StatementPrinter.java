package com.DaywiseCode.Week3.Day11.SolidPrinciples.srp;


public class StatementPrinter {
    public void printStatement(BankAccountSrp account) {

        // Single responsibility: Handle statement formatting/output logic
        System.out.println("---ACCOUNT STATEMENT---");
        System.out.println("Account: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());
        System.out.println("-----------------------");
    }
}
