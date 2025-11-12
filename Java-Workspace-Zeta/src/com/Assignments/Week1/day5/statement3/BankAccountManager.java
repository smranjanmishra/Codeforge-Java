package com.Assignments.Week1.day5.statement3;

import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

public class BankAccountManager {
    private static TreeSet<BankAccount> accounts;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        accounts = new TreeSet<>(Comparator.comparing(BankAccount::getCustomerName, String.CASE_INSENSITIVE_ORDER));

        boolean exit = false;

        while (!exit) {
            System.out.println("Bank Account Menu");
            System.out.println("1. Add New Account");
            System.out.println("2. Display All Accounts (Sorted by Name)");
            System.out.println("3. Show First and Last Customer");
            System.out.println("4. Check if Customer Name Exists");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addAccount();
                    break;
                case 2:
                    displayAccounts();
                    break;
                case 3:
                    showFirstAndLast();
                    break;
                case 4:
                    checkCustomerExists();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void addAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();

        BankAccount newAccount = new BankAccount(accNo, name, balance);

        boolean added = accounts.add(newAccount);
        if (added) {
            System.out.println("Account added successfully.");
        }
        else {
            System.out.println("Duplicate customer name. Account not added.");
        }
    }

    private static void displayAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts to display.");
        }
        else {
            System.out.println("Accounts sorted by customer name:");
            for (BankAccount acc : accounts) {
                System.out.println(acc);
            }
        }
    }

    private static void showFirstAndLast() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
        } else {
            BankAccount first = accounts.first();
            BankAccount last = accounts.last();
            System.out.println("First customer (alphabetically): " + first.getCustomerName());
            System.out.println("Last customer (alphabetically): " + last.getCustomerName());
        }
    }

    private static void checkCustomerExists() {
        System.out.print("Enter customer name to search: ");
        String name = sc.nextLine();

        boolean found = accounts.stream()
                .anyMatch(acc -> acc.getCustomerName().equalsIgnoreCase(name));

        if (found) {
            System.out.println("Customer \"" + name + "\" exists in the set.");
        }
        else {
            System.out.println("Customer \"" + name + "\" not found.");
        }
    }
}
