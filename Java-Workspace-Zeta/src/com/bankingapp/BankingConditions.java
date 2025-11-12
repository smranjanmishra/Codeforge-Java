package com.bankingapp;

public class BankingConditions {
    public static void main(String[] args) {
        double balance = 30000;
        double withDrawlAmount = 3500;

        if (withDrawlAmount <= balance) {
            balance -= withDrawlAmount;
            System.out.println("Withdrawl succesful and remianing balance is :" + balance);
        } else {
            System.out.println("Insufficinet balance");
        }

        int accountsType = 2;
        switch (accountsType) {
            case 1:
                System.out.println("Saving accoutant - minimum balance required : 1000");
                break;

            case 2:
                System.out.println("current acc - no minimum balance required");
                break;

            case 3:
                System.out.println("Fixed deposit - locked for 1 year");
                break;

            default:
                System.out.println("Invalid Accounts Number");
        }
    }
}
