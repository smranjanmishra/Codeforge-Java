package com.DaywiseCode.Week1.Day4;

public class MainMessage {
    public static void main(String[] args) {

        Message msg = () -> System.out.println("Hello world");

        msg.printMessage();
    }
}
