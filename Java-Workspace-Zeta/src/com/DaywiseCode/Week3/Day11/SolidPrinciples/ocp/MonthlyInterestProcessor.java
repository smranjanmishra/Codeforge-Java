package com.DaywiseCode.Week3.Day11.SolidPrinciples.ocp;

// Processor: Closed for modification (no change needed for new account types)
public class MonthlyInterestProcessor {

    public void processInterest(InterestBearingAccount account) {
        double interest = account.calculateInterest(); // Polymorphic call
        // Logic to add interest to the account
        System.out.println("Processing interest: " + interest);
    }
}
