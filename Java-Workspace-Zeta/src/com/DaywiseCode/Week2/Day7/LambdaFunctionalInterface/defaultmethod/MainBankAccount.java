package com.DaywiseCode.Week2.Day7.LambdaFunctionalInterface.defaultmethod;

public class MainBankAccount {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Lasya", 5000);

        // Lambdas (they don't call printReceipt inside
        Transaction deposit = (amount) -> account.deposit(amount);
        Transaction withdraw = (amount) -> account.withdraw(amount);

        // Execute then call default method on the Transaction instance
        deposit.execute(2000);
        deposit.printReceipt("Deposit", 2000);

        withdraw.execute(1000);
        withdraw.printReceipt("Withdrawal", 1000);
    }
}
