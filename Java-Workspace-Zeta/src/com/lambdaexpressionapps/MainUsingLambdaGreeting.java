package com.lambdaexpressionapps;

public class MainUsingLambdaGreeting {
    public static void main(String[] args) {
        Message message = () -> System.out.println("Hello World!");
        message.printMessage();
    }
}
