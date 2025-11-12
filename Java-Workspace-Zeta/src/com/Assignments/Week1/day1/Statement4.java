package com.Assignments.Week1.day1;

import java.util.Scanner;

public class Statement4 {

    /*  Statement-4.1

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Put the principal amount : ");
        double P = sc.nextDouble();
        System.out.println("Annual interest rate in % : ");
        double r = sc.nextDouble();
        System.out.println("Number of times interest compunted per year");
        double n = sc.nextDouble();
        for (int t = 1; t <= 5; t++) {
            double A = P * Math.pow(1 + r / (100 * n), n * t);
            System.out.printf("Balance at the end of year %d: %.2f%n", t, A);
        }
    }
     */

    /*  Statement-4.2

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Initial balance :");
        double balance = sc.nextDouble();

        while (balance > 0) {
            System.out.println("Put the amount to withdraw : ");
            double withdraw = sc.nextDouble();

            if (withdraw == 0) {
                break;
            }
            if (withdraw <= balance) {
                balance -= withdraw;
                System.out.println("Withdraw succesfull : " + balance);
            } else {
                System.out.println("Insufficient balance");
            }
        }
        System.out.println("Chalo kam hogeya");
    }
     */

    // Statement-4.3
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 10000;
        int choice;

        do {
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current balance : " + balance);
                    break;
                case 2:
                    System.out.println("Put the amount to deposit : ");
                    double deposit = sc.nextDouble();
                    balance += deposit;
                    System.out.println("Amount deposited and new balance is : " + balance);
                    break;
                case 3:
                    System.out.println("Amount to withdraw : ");
                    double withDraw = sc.nextDouble();
                    if (withDraw <= balance) {
                        balance -= withDraw;
                        System.out.println("Withdraw success and new balance is : " + balance);
                    }
                    else {
                        System.out.println("Insufficient balance");
                    }
                    break;
                case 4:
                    System.out.println("Exiting chalo bye bye");
                    break;
                default:
                    System.out.println("Invalid choice. Try Again");
            }
        }
        while (choice != 4);
    }
}