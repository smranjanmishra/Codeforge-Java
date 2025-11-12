package com.DaywiseCode.Week1.Day1;

public class BankingCondition {
    public static void main(String[] args) {
        double balance = 3000;
        double withdrawalAmount = 3500;

        //if else condition
        if (withdrawalAmount <= balance) {
            balance -= withdrawalAmount;
            System.out.println("withdrawal successful! Remaning Balance" + balance);
        } else {
            System.out.println("Insufficient Balance");
        }

        //switch condition
        int accounttype = 2; // 1 = saving , 2= current , 3 = Fixed Deposit
        switch (accounttype) {
            case 1:
                System.out.println("Savings Account - Min balance required : 1000");
                break;
            case 2:
                System.out.println("Current Account - No minimum balance required");
                break;
            case 3:
                System.out.println("Fixed Deposit Account - locked for 1 year");
                break;
            default:
                System.out.println("Invalid Account Number");
        }

    }
}
