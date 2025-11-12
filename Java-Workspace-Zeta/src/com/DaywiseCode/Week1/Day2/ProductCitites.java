package com.DaywiseCode.Week1.Day2;

import java.util.Scanner;

public class ProductCitites {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int products[][] = new int[3][5];

        for(int i=0;i<3;i++){
            for(int j=0;j<5;j++){
                products[i][j] = sc.nextInt();
            }
        }
        String msg ;
        // printing output
        for(int i=0;i<3;i++){
            for(int j=0;j<5;j++){
                System.out.print(products[i][j] + " ");
            }
            System.out.println();
        }
    }
}
