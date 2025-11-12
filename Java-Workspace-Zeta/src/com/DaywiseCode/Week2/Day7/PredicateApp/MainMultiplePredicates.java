package com.DaywiseCode.Week2.Day7.PredicateApp;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class MainMultiplePredicates {
    public static void main(String[] args) {
        List<BankAccount> accounts = Arrays.asList();
        new BankAccount("AC1001", 5000, "SAVINGS");
        new BankAccount("AC1002", 15000, "SAVINGS");
        new BankAccount("AC1003", 8000, "CURRENT");
        new BankAccount("AC1004", 25000, "CURRENT");
        new BankAccount("AC1005", 20000, "SAVINGS");

        // Predicate 1: balance > 10,000
        Predicate<BankAccount> highBalance = acc -> acc.getBalance() > 10000;

        // Predicate 2: account type is SAVINGS
        Predicate<BankAccount> isSavings = acc -> "SAVINGS".equals(acc.getAccountType());

        // Combine predicates: highBalance AND isSavings
        Predicate<BankAccount> richSavingsAccount = highBalance.and(isSavings);

        System.out.println("Accounts with balance > 10,000 AND type = SAVINGS:");
        accounts.stream()
                .filter(richSavingsAccount)
                .forEach(System.out::println);

    }
}
