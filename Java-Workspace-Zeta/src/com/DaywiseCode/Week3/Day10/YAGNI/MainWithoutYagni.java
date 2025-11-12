package com.DaywiseCode.Week3.Day10.YAGNI;

public class MainWithoutYagni {

    public static void main(String[] args) {
        final String accountNumber;
        double balance = 0;

        SavingsAccount savingAccount = new SavingsAccount("mdb456789");
        accountNumber = savingAccount.getAccountNumber();
        balance = savingAccount.getBalance();
        System.out.println("balance" + balance);

        savingAccount.deposit(50000);
        balance = savingAccount.getBalance();
        System.out.println("Balance " + balance);

        savingAccount.withdraw(9090);
        balance = savingAccount.getBalance();
        System.out.println("balance " + balance);
    }
}