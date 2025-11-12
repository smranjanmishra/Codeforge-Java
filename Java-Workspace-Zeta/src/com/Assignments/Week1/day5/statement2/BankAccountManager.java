package com.Assignments.Week1.day5.statement2;

import java.util.HashSet;
import java.util.Scanner;

public class BankAccountManager {
    private static HashSet<BankAccount> accounts = new HashSet<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("Bank Account Menu");
            System.out.println("1. Add New Account");
            System.out.println("2. Remove Account");
            System.out.println("3. Display All Accounts");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addAccount();
                    break;
                case 2:
                    removeAccount();
                    break;
                case 3:
                    displayAccounts();
                    break;
                case 4:
                    exit = true;
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void addAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        sc.nextLine(); // consume newline

        BankAccount newAccount = new BankAccount(accNo, name, balance);
        if (accounts.contains(newAccount)) {
            System.out.println("Account with this number already exists. Cannot add duplicate.");
        } else {
            accounts.add(newAccount);
            System.out.println("Account added successfully.");
        }
    }

    private static void removeAccount() {
        System.out.print("Enter Account Number to remove: ");
        String accNo = sc.nextLine();

        BankAccount dummyAccount = new BankAccount(accNo, "", 0.0);
        if (accounts.remove(dummyAccount)) {
            System.out.println("Account removed successfully.");
        }
        else {
            System.out.println("No account found with that number.");
        }
    }

    private static void displayAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts to display.");
        } else {
            System.out.println("List of Bank Accounts");
            for (BankAccount acc : accounts) {
                System.out.println(acc);
            }
        }
    }
}
