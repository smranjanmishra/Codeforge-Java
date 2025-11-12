package com.DaywiseCode.Week2.Day9;

import java.util.Scanner;

public class Calculator {
    Scanner sc = new Scanner(System.in);
    float num1, num2, result;

    public Calculator(float num1, float num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public Calculator() {

    }

    public void dataReader() {
        System.out.println("Enter 1st number");
        num1 = sc.nextFloat();
        System.out.println("Enter 2nd number");
        num2 = sc.nextFloat();
    }

    public void numAdd() {
        result = num1 + num2;
    }

    public void numSub() {
        result = num1 - num2;
    }

    public void numMult() {
        result = num1 * num2;
    }

    public void numDiv() {
        result = num1 / num2;
    }

    public void showResult() {
        System.out.println("Result : " + result);
    }
}
