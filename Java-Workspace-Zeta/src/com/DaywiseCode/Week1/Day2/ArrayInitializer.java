package com.DaywiseCode.Week1.Day2;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayInitializer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int scores[] = new int[5];
        System.out.println("Enter 5 scores");
        // teaking input from user upto 5
        for(int i=0;i<5;i++){
            scores[i] = sc.nextInt();
//            System.out.println(scores[i]);
        }
        // printing values of arrays using different inputs

        // 1 : using index for loop
        for(int i=0;i<5;i++){
            System.out.println("value at index " + i + " is " + scores[i]);
        }
        //using for each loop
        System.out.print("[");
        for(int val : scores) System.out.print(val + ", ");
        System.out.println("]");
        System.out.println();


        // using Arrays.toString
        System.out.println(Arrays.toString(scores));
    }
}
