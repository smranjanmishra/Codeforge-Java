package com.Assignments.Week2.day7;

import java.util.Scanner;
import java.util.function.Function;

public class BankUtilityApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Account currentAccount = null;

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Check account balance eligibility");
            System.out.println("2. Display account details");
            System.out.println("3. Create a new account");
            System.out.println("4. Calculate interest on balance");
            System.out.println("5. Demonstrate Higher-Order Function");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    // Check account balance eligibility
                    if (currentAccount != null && FunctionalInterfaces.hasMinBalance.test(currentAccount)) {
                        System.out.println("Eligible for transactions (balance >= 1000).");
                    } else {
                        System.out.println("Not eligible (balance < 1000).");
                    }
                    break;

                case 2:
                    // Display account details
                    if (currentAccount != null) {
                        FunctionalInterfaces.printAccount.accept(currentAccount);
                    } else {
                        System.out.println("No account created yet.");
                    }
                    break;

                case 3:
                    // Create a new account
                    currentAccount = FunctionalInterfaces.createAccount.get();
                    System.out.println("Account created successfully!");
                    break;

                case 4:
                    // Calculate interest on balance
                    if (currentAccount != null) {
                        double interest = FunctionalInterfaces.calculateInterest.apply(currentAccount);
                        double totalBalanceWithInterest = FunctionalInterfaces.applyInterestAndReturnBalance.apply(currentAccount);
                        System.out.println("Interest: " + interest);
                        System.out.println("Balance with interest: " + totalBalanceWithInterest);
                    } else {
                        System.out.println("No account to calculate interest.");
                    }
                    break;

                case 5:
                    // Demonstrate Higher-Order Function
                    if (currentAccount != null) {
                        Function<Account, Double> newFunction = FunctionalInterfaces.hof.apply(FunctionalInterfaces.calculateInterest);
                        double result = newFunction.apply(currentAccount);
                        System.out.println("Modified interest with HOF: " + result);
                    } else {
                        System.out.println("No account to apply Higher-Order Function.");
                    }
                    break;

                case 6:
                    // Exit
                    System.out.println("Exiting the program.");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
