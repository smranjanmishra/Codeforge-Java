package com.ConCurrencyApp.FutureCallable;

import java.util.concurrent.Callable;

public class MyCallableTask implements Callable<String> {
    private String name;

    public MyCallableTask(String name) {
        this.name = name;
    }

    public String call() throws Exception {
        System.out.println("Task " + name + " is running in:..." +
                Thread.currentThread().getName());

        Thread.sleep(2000);
        return "Hello you are " + name;
    }
}
