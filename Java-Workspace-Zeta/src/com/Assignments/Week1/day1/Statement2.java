package com.Assignments.Week1.day1;

public class Statement2 {
    public static void main(String[] args) {
        double principalAmount = 50000;
        double rateOfInterest = 5.5;
        double timePeriod = 2;

        double simpleInterest = (principalAmount * rateOfInterest * timePeriod) / 100;
        double finalBalance = principalAmount + simpleInterest;

        System.out.println("Simple Interest is : " + simpleInterest);
        System.out.println("Final Balance is : " + finalBalance);
    }
}
