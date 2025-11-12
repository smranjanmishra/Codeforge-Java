package com.DaywiseCode.Week1.Day1;

public class BankingLoops {
    public static void main(String[] args) {
        double balance = 10000;
        double emi = 2000;

        // for loop simulate 6 emi payments
        System.out.println("EMI PAYMENT Schedule");
        for(int month = 1; month <= 5; month++) {
            balance -=emi;
            System.out.println("Month " + month + " | Balance after EMI " + balance);
        }

        //while loop: simulate deposits until target is reached
        double deposit = 1000;
        double target = 20000;
        int months  = 0;

        while(balance < target){
            balance += deposit;
            months++;
        }
        System.out.println("Target reached in " + months + "months with balance " + balance);


        //do while : show minimum on transaction
        int transactionCount = 0;
        do{
            System.out.println("Processing transaction #" + (transactionCount+1) );
            transactionCount++;
        }
        while(transactionCount <3);

    }
}
