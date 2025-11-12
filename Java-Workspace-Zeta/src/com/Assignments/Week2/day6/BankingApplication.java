package com.Assignments.Week2.day6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankingApplication {

    static List<BankAccount> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    showAllAccounts();
                    break;
                case 3:
                    searchAccount();
                    break;
                case 4:
                    updateAccount();
                    break;
                case 5:
                    deleteAccount();
                    break;
                case 6:
                    showHighBalanceAccounts();
                    break;
                case 7:
                    System.out.println("Thank you");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 7);
    }

    // Menu show karne wala function
    static void showMenu() {
        System.out.println("1. Create account");
        System.out.println("2. Show all Accounts");
        System.out.println("3. Search account");
        System.out.println("4. Deposit / withdraw");
        System.out.println("5. Delete account");
        System.out.println("6. Show high balance accounts");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    // This is for creating a new bank account
    static void createAccount() {
        System.out.print("Enter Account Number: ");
        int number = Integer.parseInt(sc.nextLine());

        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == number) {
                System.out.println("Account already exists.");
                return;
            }
        }
        System.out.print("Enter a name");
        String name = sc.nextLine();
        System.out.print("Enter starting balance");
        double balance = Double.parseDouble(sc.nextLine());
        BankAccount newAcc = new BankAccount(number, name, balance);
        accounts.add(newAcc);
        System.out.println("Account created successfully");
    }

    // To show all the accounts
    static void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found");
            return;
        }

        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
    }

    // Account search karne ke liye
    static void searchAccount() {
        System.out.print("Enter Account Number: ");
        int number = Integer.parseInt(sc.nextLine());

        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == number) {
                System.out.println("Account Found: " + acc);
                return;
            }
        }

        System.out.println("Account not found.");
    }

    // This is for deposit or withdraw
    static void updateAccount() {
        System.out.print("Enter Account Number: ");
        int number = Integer.parseInt(sc.nextLine());

        BankAccount found = null;
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == number) {
                found = acc;
                break;
            }
        }

        if (found == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.print("Enter your choice: ");
        int op = Integer.parseInt(sc.nextLine());

        if (op == 1) {
            System.out.print("Enter amount to deposit: ");
            double amount = Double.parseDouble(sc.nextLine());
            found.deposit(amount);
            System.out.println("Deposited. New Balance: " + found.getBalance());
        } else if (op == 2) {
            System.out.print("Enter amount to withdraw: ");
            double amount = Double.parseDouble(sc.nextLine());
            if (found.withdraw(amount)) {
                System.out.println("Withdrawn. New Balance: " + found.getBalance());
            } else {
                System.out.println("Not enough balance.");
            }
        } else {
            System.out.println("Invalid operation.");
        }
    }

    // Account delete karne ke liye
    static void deleteAccount() {
        System.out.print("Enter Account Number: ");
        int number = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber() == number) {
                accounts.remove(i);
                System.out.println("Account deleted.");
                return;
            }
        }

        System.out.println("Account not found.");
    }

    // High balance accounts dikhane ke liye
    static void showHighBalanceAccounts() {
        System.out.print("Enter minimum balance: ");
        double minBalance = Double.parseDouble(sc.nextLine());

        boolean found = false;
        for (BankAccount acc : accounts) {
            if (acc.getBalance() > minBalance) {
                System.out.println(acc);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No accounts found with balance above " + minBalance);
        }
    }
}