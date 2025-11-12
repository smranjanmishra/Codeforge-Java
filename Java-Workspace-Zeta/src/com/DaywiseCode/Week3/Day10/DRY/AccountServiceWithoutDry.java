package com.DaywiseCode.Week3.Day10.DRY;

public class AccountServiceWithoutDry {

    private static final double MIN_AMOUNT = 1;

    private String sender = "Bansal", recipient;
    private double balance;

    public AccountServiceWithoutDry(double balance) {
        this.balance = balance;
    }
    public String transferFunds(String recipient, double amount){

        if(amount<=0){
            return "Error, amount must be positive";
        }
        if(amount<MIN_AMOUNT){
            return "Error Transfer amount must be at least" + MIN_AMOUNT;
        }
        if(balance<amount){
            return "Error, Insufficient funds";
        }
        balance-= amount;
        return "Funds transferred from " + sender + "to recipient";
    }

    public String processPayment(String merchant, double amount){

        if(amount<=0){
            return "Error, amount must be positive";
        }
        if(amount<MIN_AMOUNT){
            return "Error Transfer amount must be at least" + MIN_AMOUNT;
        }
        if(balance<amount){
            return "Error, Insufficient funds";
        }
        balance-=amount;
        return "Payment processed";
    }
}
