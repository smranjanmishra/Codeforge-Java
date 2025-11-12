package com.DaywiseCode.Week2.Day6.functionalInterface;

public class MainTransaction {
    public static void main(String[] args) {
        // Lambda expression implementing Transaction
        Transaction deposit = (double amount) ->System.out.println("Deposited " + amount);
        deposit.execute(1000);
    }
}
