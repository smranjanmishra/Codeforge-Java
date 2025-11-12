package com.methodoverriding;

public class MainBankAccountOverriding {
    public static void main(String[] args) {
        BankAccount acc1 = new SavingsAccount();
        BankAccount acc2 = new CurrentAccount();

        acc1.accountType();
        System.out.println("Interest Rate : " + acc1.getInterestRate() + "%");
        acc2.accountType();
        System.out.println("Interest Rate : " + acc2.getInterestRate() + "%");
    }
}
