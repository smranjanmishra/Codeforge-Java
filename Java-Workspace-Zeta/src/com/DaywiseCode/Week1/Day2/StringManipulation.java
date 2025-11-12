package com.DaywiseCode.Week1.Day2;

public class StringManipulation {
    public static void main(String[] args) {
        String str1 = new String("Hello");
        String str2 = new String("Hello");
        // false because 2 string objects referred by 2 references
        System.out.println(str1==str2);
        // true because equals compare values stored inside string
        System.out.println(str1.equals(str2));
    }
}
