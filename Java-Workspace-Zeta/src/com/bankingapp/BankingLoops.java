package com.bankingapp;

public class BankingLoops {
    public static void main(String[] args) {
        double balance = 100000;
        double emi = 2000;

        System.out.println("EMI Payment Schedule : ");
        for (int month = 1; month <= 12; month++) {
            balance -= emi;
            System.out.println("Month " + month + " | Balance after EMI : " + balance);
        }

        double deposit = 1000;
        double target = 20000;
        int months = 0;

        while (balance < target) {
            balance += deposit;
            months++;
        }
        System.out.println("Target reached in " + months + " months with balance : " + balance);

        int transactionCount = 0;
        do {
            System.out.println("Processing Tranasction # " + (transactionCount + 1));
            transactionCount++;
        }
        while (transactionCount < 3);
    }
}
