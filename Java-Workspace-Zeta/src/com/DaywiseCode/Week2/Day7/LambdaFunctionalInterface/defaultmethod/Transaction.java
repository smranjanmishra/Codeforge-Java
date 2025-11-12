package com.DaywiseCode.Week2.Day7.LambdaFunctionalInterface.defaultmethod;

@FunctionalInterface
public interface Transaction {

    void execute(double amount); // Single abstract method (SAM)

    // Default method for common behaviour (logging)
    default void printReceipt (String transactionType, double amount) {
        System.out.println("---Receipt---");
        System.out.println("Transaction: " + transactionType);
        System.out.println("Amount: " + amount);
        System.out.println("Status: Successful");
        System.out.println("-----------------\n");
    }
}
