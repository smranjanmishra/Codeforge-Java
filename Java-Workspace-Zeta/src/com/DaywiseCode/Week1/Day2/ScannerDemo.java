package com.DaywiseCode.Week1.Day2;

import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Please enter an integer value ");
        num = sc.nextInt();
        System.out.println("You entered : " + num);
    }
}
