package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonlsp;

public class BankClient {

    // Client code expecting all Accounts to be fully Withdrawable
    public void doTransaction(Account account, double amount) {
        // This will crash if a FixedDepositAccount is passed
        account.withdraw(amount);
    }
}
