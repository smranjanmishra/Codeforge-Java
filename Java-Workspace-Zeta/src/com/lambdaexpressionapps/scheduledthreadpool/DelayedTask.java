package com.lambdaexpressionapps.scheduledthreadpool;

public class DelayedTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Task executed after delaying 3 seconds by " +
                Thread.currentThread().getName());
    }
}
