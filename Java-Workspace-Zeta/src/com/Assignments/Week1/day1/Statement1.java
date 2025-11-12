package com.Assignments.Week1.day1;

public class Statement1 {
    public static void main(String[] args) {
        String customerName = "Soumya Mishra";
        long accountNumber = 12345678910l;
        double balance = 25000.75;
        boolean isActive = true;

        System.out.println("Name is : " + customerName);
        System.out.println("Account number is : " + accountNumber);
        System.out.println("Balance is : " + balance);
        System.out.println("Active Status :" + (isActive ? " Active" : " Inactive"));
    }
}