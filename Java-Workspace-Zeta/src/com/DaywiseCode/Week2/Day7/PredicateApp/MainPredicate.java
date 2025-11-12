package com.DaywiseCode.Week2.Day7.PredicateApp;

import java.util.function.Predicate;

public class MainPredicate {
    public static void main(String[] args) {
        // Predicate: check if balance is greater than 10,000
        Predicate<Double> highBalance = balance -> balance >= 10000.00;
        System.out.println("is Balance > 10000.00" + highBalance.test(5000.0)); // false
        System.out.println("is Balance > 10000.00" + highBalance.test(15000.0)); // true
    }
}
