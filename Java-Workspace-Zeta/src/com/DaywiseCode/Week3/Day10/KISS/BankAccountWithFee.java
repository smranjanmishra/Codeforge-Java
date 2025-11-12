package com.DaywiseCode.Week3.Day10.KISS;

public class BankAccountWithFee {

    private static final double MONTHLY_FEE = 5;
    private static final double MIN_BALANCE_WAIVER = 500;

    private double balance;

    public BankAccountWithFee(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void applyMonthlyFee(){
        double fee;

        if(balance<MIN_BALANCE_WAIVER){
            fee = MONTHLY_FEE;
        }
        else{
            fee = 0;
        }
        balance-=fee;
        System.out.println("Fee applied" + fee);
    }
}
