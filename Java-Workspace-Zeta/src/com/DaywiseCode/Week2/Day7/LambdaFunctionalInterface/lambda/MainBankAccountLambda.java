package com.DaywiseCode.Week2.Day7.LambdaFunctionalInterface.lambda;

public class MainBankAccountLambda {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Kiran", 5000);

        // Deposit transaction using lambda (Runnable)
        // An interface reference should be given for lambda expression
        Runnable deposit = () -> account.deposit(2000);

        // Withdraw transaction using lambda (Runnable)
        Runnable withdraw = () -> account.withdraw(3000);

        // Execute transactions
        deposit.run();
        withdraw.run();
    }
}
