package com.DaywiseCode.Week2.Day7.ConsumerApp;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class MainConsumerAccount {
    public static void main(String[] arrayList) {
        List<BankAccount> accounts = Arrays.asList(
                new BankAccount("AC1001", 5000),
                new BankAccount("AC1002", 15000),
                new BankAccount("AC1003", 25000)
                );

        // Consumer: Print formatted account info -- Receives all object as input
        Consumer<BankAccount> printAccount = acc ->
                System.out.println("Account " + acc.getAccountNumber() + " | Balance: " + acc.getBalance());


        // Use forEach with Consumer
        accounts.forEach(printAccount);

        // with andThen() method
        System.out.println("With balance details..!");
        Consumer<BankAccount> printBal = acc -> System.out.println("Balance: " + acc.getBalance());
        Consumer<BankAccount> combined = printAccount.andThen(printBal);
        accounts.forEach(combined);
    }
}


