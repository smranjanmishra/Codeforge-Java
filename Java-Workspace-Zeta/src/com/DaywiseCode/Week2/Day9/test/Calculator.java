package com.DaywiseCode.Week2.Day9.test;

public class Calculator {
    public int add(int num1, int num2) {
        return num1 + num2;
    }

    public int substract(int num1, int num2) {
        return num1 - num2;
    }

    public int multiply(int num1, int num2) {
        return num1 * num2;
    }

    public int divison(int num1, int num2) {
        if (num2 == 0) {
            throw new IllegalArgumentException("Divison by zero is not allowed");
        }
        return num1 / num2;
    }
}
