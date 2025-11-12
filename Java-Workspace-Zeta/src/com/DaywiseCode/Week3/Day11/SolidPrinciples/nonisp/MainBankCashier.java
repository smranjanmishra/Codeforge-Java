package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonisp;

public class MainBankCashier {
    public static void main(String[] args) {
        IBankEmployee cashier = new BankCashier();
        cashier.approveLoanApplication();
        cashier.createNewAccount();
        cashier.manageATMRefill();
        cashier.processCustomerDeposit();
    }
}
