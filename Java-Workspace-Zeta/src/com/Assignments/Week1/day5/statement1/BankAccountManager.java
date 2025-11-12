package com.Assignments.Week1.day5.statement1;

import java.util.ArrayList;
import java.util.Scanner;

public class BankAccountManager {
    private static ArrayList<BankAccount> accountList = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("1. Add new bank account");
            System.out.println("2. Display all accounts");
            System.out.println("3. Search accounts with Balance > amount");
            System.out.println("4. Exit");
            System.out.print("Enter your choice");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addNewAccount();
                    break;
                case 2:
                    displayAllAccounts();
                    break;
                case 3:
                    searchByBalance();
                    break;
                case 4:
                    exit = true;
                    System.out.println("Exiting. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-4.");
            }
        }
    }

    private static void addNewAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();
        sc.nextLine(); // consume newline

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        BankAccount newAccount = new BankAccount(accNo, name, balance);
        accountList.add(newAccount);

        System.out.println("Bank account added successfully!");
    }

    // Display all accounts
    private static void displayAllAccounts() {
        if (accountList.isEmpty()) {
            System.out.println("No accounts to display.");
        } else {
            System.out.println("\nList of Bank Accounts:");
            for (BankAccount acc : accountList) {
                System.out.println(acc);
            }
        }
    }

    private static void searchByBalance() {
        System.out.print("Enter minimum balance to search: ");
        double minBalance = sc.nextDouble();

        boolean found = false;
        for (BankAccount acc : accountList) {
            if (acc.getBalance() > minBalance) {
                System.out.println(acc);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No accounts found with balance greater than $" + minBalance);
        }
    }
}
