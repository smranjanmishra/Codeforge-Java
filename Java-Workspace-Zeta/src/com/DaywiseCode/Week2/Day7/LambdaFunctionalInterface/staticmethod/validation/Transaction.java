package com.DaywiseCode.Week2.Day7.LambdaFunctionalInterface.staticmethod.validation;

public interface Transaction {

    void execute(double amount);

    // static utility method for validation
    static boolean validateAmount(double amount) {
        return amount > 0;
    }
}
