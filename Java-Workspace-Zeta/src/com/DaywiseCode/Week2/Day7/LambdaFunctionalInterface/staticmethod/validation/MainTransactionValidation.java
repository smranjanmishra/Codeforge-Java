package com.DaywiseCode.Week2.Day7.LambdaFunctionalInterface.staticmethod.validation;

public class MainTransactionValidation {
    public static void main(String[] args) {

        Transaction deposit = (amount) -> {
            if (Transaction.validateAmount(amount)) { // static method invocation
                System.out.println("Deposited " + amount);
            } else {
                System.out.println("Invalid amount! Amount is -ve");
            }
        };

        deposit.execute(500);
        deposit.execute(-200); // Invalid
    }
}
