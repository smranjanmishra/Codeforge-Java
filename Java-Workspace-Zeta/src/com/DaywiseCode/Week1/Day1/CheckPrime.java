package com.DaywiseCode.Week1.Day1;

import java.util.Scanner;

public class CheckPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a positive integer greater than 1 ");
        int num = sc.nextInt();

        boolean isPrime = true;

        for(int i=2;i*i<=num;i++){
            if(num%i==0){
                isPrime = false;
                break;
            }
        }
        if(!isPrime) System.out.println("The number you entered is prime");
        else System.out.println("The number you entered is not prime");
    }
}
