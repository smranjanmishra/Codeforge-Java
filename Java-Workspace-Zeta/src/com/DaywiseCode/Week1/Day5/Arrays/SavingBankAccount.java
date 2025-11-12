package com.DaywiseCode.Week1.Day5.Arrays;

public class SavingBankAccount {
    private int accountNo;
    private float balance;

    public SavingBankAccount(int accountNo, float balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "SavingBankAccount{" +
                "accountNo=" + accountNo +
                ", balance=" + balance +
                '}';
    }
}
