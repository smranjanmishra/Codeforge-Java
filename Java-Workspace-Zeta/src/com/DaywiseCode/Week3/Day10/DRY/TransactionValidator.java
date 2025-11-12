package com.DaywiseCode.Week3.Day10.DRY;

public class TransactionValidator {
    public static final double MIN_AMOUNT = 0.01;

    public static String validateAmount(double amount) {
        if (amount <= 0) {
            return "Amount must be greater than 0.";
        }
        if (amount < MIN_AMOUNT) {
            return "Error : Transaction amount must be greater than 0."+String.format("%.2f",MIN_AMOUNT)    ;
        }
        return null;
    }
}
