package com.bankingapp;

public class Bank {
    public static void main(String[] args) {
        String customerName = "Soumya";
        String bankName = "Zeta";
        int balance = 65000;
        double deposit = 25000;
        double withDrawl = 4000;
        String accNumber = "25789642719";
        boolean isActive = true;
        double interestRate = 0.5;

        balance += deposit;
        balance -= withDrawl;

        double interst = balance + interestRate;

        boolean eligibleForLoan = balance > 5000 && interst > 200;

        System.out.println("Update balance : " + balance);
        System.out.println("Interest is : " + interst);
        System.out.println("Loan eligibility : " + eligibleForLoan);
    }
}
