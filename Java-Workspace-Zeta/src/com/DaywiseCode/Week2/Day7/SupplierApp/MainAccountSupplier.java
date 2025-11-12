package com.DaywiseCode.Week2.Day7.SupplierApp;

import java.util.List;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MainAccountSupplier {
    public static void main(String[] args) {
        // Supplier: generate random account number
        Supplier<String> accountNumberSupplier = () -> "AC" + new Random().nextInt(10000);

        // Create new accounts using supplier - Returns Random AccountNumbers for all objects
        BankAccount acc1 = new BankAccount(accountNumberSupplier.get(), 10000);
        BankAccount acc2 = new BankAccount(accountNumberSupplier.get(), 25000);

        System.out.println("New Accounts Created: ");
        System.out.println(acc1);
        System.out.println(acc2);

        // Multiple accounts creation with Supplier
        // Collectors -> collects all Stream elements into a List.
        System.out.println("Below Multiple Accounts creation using Supplier");
        List<BankAccount> accountList;
        accountList = Stream.generate(() -> new BankAccount(accountNumberSupplier.get(), 10000))
                .limit(5)
                .collect(Collectors.toList());

        accountList.forEach(System.out::println);
    }
}
