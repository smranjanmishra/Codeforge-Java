package com.ConCurrencyApp.FutureCallable;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureInterfaceApp {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Future<String> future = executor.submit(new MyCallableTask("Task1"));
        System.out.println("Main thread is doing other work");
        System.out.println("Is task done: " + future.isDone());

        try {
            String result = future.get();
            System.out.println("Result from future: " + result);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        System.out.println("Is task done now: " + future.isDone());
        executor.shutdown();
    }
}
