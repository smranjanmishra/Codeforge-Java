package com.DaywiseCode.Week1.Day2;

public class StringBufferManipulation {
    public static void main(String[] args) {
        StringBuffer strBuf = new StringBuffer("Hello, ");
        System.out.println(strBuf);

        strBuf.append("How ");
        System.out.println(strBuf);

        strBuf.append("are you");
        System.out.println(strBuf);

        System.out.println(strBuf.length());

        strBuf.deleteCharAt(4);
        System.out.println(strBuf);

    }
}
