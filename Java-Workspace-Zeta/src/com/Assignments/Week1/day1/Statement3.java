package com.Assignments.Week1.day1;

import java.util.Scanner;

public class Statement3 {

    /*  Statement-3.1

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Put your salary here : ");
        double salary = sc.nextDouble();
        System.out.println("Enter credit Score : ");
        int creditScore = sc.nextInt();
        if (salary > 30000 && creditScore > 700) {
            System.out.println("You are eligible for loan");
        }
        else {
            System.out.println("Not eligible for loan");
        }
    }
    */

    // Statement-3.2
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select the option : ");

        int accountType = sc.nextInt();
        switch (accountType) {
            case 1:
                System.out.println("Saving account");
                break;
            case 2:
                System.out.println("Current account");
                break;
            case 3:
                System.out.println("Fixed deposit");
                break;
            default:
                System.out.println("Invalid account");
        }
    }
}
