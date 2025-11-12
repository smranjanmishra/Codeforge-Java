package com.Assignments.Week2.day7;

import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaces {
    // 1. Predicate: checks if account balance is greater than or equal to 1000
    public static Predicate<Account> hasMinBalance = account -> account.balance >= 1000;

    // 2. Consumer: prints account details
    public static Consumer<Account> printAccount = account -> System.out.println(account);

    // 3. Supplier: creates new account from user input
    public static Supplier<Account> createAccount = () -> {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter account holder's name:");
        String name = scanner.nextLine();
        System.out.println("Enter initial balance:");
        double balance = scanner.nextDouble();
        return new Account(name, balance);
    };

    // 4. Function + andThen/compose: calculates interest
    public static Function<Account, Double> calculateInterest = account -> account.balance * 0.05;
    public static Function<Account, Double> applyInterestAndReturnBalance = calculateInterest.andThen(interest -> interest + 100);

    // 5. Higher-Order Function (HOF): accepts a function as parameter and returns a new function
    public static Function<Function<Account, Double>, Function<Account, Double>> hof = func -> account -> {
        double result = func.apply(account);
        return result + 200;  // Adds an extra value to the result
    };
}
