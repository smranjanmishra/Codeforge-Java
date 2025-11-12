package com.withjoin;

public class MainBankaTransction {
    public static void main(String[] args) {
        BankTransction deposit = new BankTransction("Deposit");
        BankTransction withdrawl = new BankTransction("Deposit");
        BankTransction balanceenquiry = new BankTransction("Deposit");

        deposit.start();
        try {
            deposit.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        withdrawl.start();
        try {
            withdrawl.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        balanceenquiry.start();
        try {
            balanceenquiry.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All transctions completed & Main thread ends");
    }
}
