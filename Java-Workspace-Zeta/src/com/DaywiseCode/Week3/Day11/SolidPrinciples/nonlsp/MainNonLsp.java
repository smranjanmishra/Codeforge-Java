package com.DaywiseCode.Week3.Day11.SolidPrinciples.nonlsp;

public class MainNonLsp {
    public static void main(String[] args) {

        FixedDepositAccount fixedDepositAccount = new FixedDepositAccount();
        fixedDepositAccount.withdraw(50000.00);

        BankClient bankClient = new BankClient();
        bankClient.doTransaction(fixedDepositAccount, 5000.00);
    }
}
