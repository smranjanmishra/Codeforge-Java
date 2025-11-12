package com.DaywiseCode.Week3.Day10.KISS;

public class MainBankAccountWithKissFee {
    public static void main(String[] args) {
        BankAccountWithFee account1 = new BankAccountWithFee(5000);
        System.out.println("Account1 created with balance " + account1.getBalance());

        System.out.println("Applying monthly fee to account1");
        account1.applyMonthlyFee();
        System.out.println("Updated balance after fee"+ account1.getBalance());

        BankAccountWithFee account2 = new BankAccountWithFee(1200);
        System.out.println("Account2 created with balance " + account2.getBalance());

        System.out.println("Applying monthly fee to account1");
        account2.applyMonthlyFee();
        System.out.println("Updated balance after fee"+ account2.getBalance());

        System.out.println("Thank you for using our application");
    }

}
