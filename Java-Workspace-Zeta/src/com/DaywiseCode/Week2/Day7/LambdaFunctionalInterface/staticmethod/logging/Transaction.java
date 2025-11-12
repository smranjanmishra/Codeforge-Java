package com.DaywiseCode.Week2.Day7.LambdaFunctionalInterface.staticmethod.logging;

public interface Transaction {
    // Static method for logging
    void execute (double amount); // Single Abstract method (SAM)

    static void log(String message) {
        System.out.println("[Transaction Log] " + message); // Logging messages should be in square braces []
    }
}
