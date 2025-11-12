package com.arrays.arrayofobjects;

public class SavingBankAccount {
    private int accNum;
    private float balance;

    public SavingBankAccount(int accNum, float balance) {
        this.accNum = accNum;
        this.balance = balance;
    }

    public int getAccNum() {
        return accNum;
    }

    public void setAccNum(int accNum) {
        this.accNum = accNum;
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
                "accNum=" + accNum +
                ", balance=" + balance +
                '}';
    }
}
