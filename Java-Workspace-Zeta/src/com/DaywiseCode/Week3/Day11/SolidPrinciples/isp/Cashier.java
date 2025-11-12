package com.DaywiseCode.Week3.Day11.SolidPrinciples.isp;

//The Cashier now only implements the interfaces relevant to their role.
public class Cashier implements IAccountService {
    @Override
    public void processCustomerDeposit() {
        System.out.println("Teller: Processing customer deposit.");
    }

    @Override
    public void createNewAccount() {
        System.out.println("Teller: Creating new customer account.");
    }
    // No more useless/dummy methods
}
