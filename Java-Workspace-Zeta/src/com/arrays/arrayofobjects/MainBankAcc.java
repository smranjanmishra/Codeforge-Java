package com.arrays.arrayofobjects;

import java.util.*;
public class MainBankAcc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SavingBankAccount savingBankAccount[] = new SavingBankAccount[5];

        for (int index=0; index<savingBankAccount.length; index++) {
            int accNo;
            float balance;
            System.out.println("Enter the accNo and Balance : ");
            accNo = sc.nextInt();
            balance = sc.nextFloat();

            savingBankAccount[index] = new SavingBankAccount(accNo, balance);
        }

        for (int index=0; index<savingBankAccount.length; index++) {
            System.out.println(savingBankAccount[index]);
        }
    }
}