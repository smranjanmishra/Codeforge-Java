package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonisp;

public class BankCashier implements IBankEmployee {
    @Override
    public void processCustomerDeposit() {
        System.out.println("Teller: Processing customer deposit.");
    }

    @Override
    public void approveLoanApplication() {
        // VIOLATION: A Teller doesn't approve loans. We must add a useless implementation
        throw new UnsupportedOperationException("Teller cannot approve loans.");
    }

    @Override
    public void manageATMRefill() {
        // VIOLATION: A Teller doesn't manage ATM logistics
        throw new UnsupportedOperationException("Teller cannot manage ATM logistics.");
    }

    @Override
    public void createNewAccount() {
        System.out.println("Teller: Creating new account.");
    }
}
