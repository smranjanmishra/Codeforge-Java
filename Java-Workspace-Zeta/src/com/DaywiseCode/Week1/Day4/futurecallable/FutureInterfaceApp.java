package com.DaywiseCode.Week1.Day4.futurecallable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureInterfaceApp {
    public static void main(String[] args) throws Exception{
        // Create an executor service with 2 threads
        ExecutorService executor = Executors.newFixedThreadPool(2);

        //submit a Callable task
        Future<String> future = executor.submit(new MyCallableTask("task1"));

        // Check if task is done
        System.out.println("Is task done?" + future.isDone());

        //Get the result (blocks until computation is complete)
        String result = future.get();
        System.out.println("Result from Future: " + result);

        // Check again if task is done
        System.out.println("Is task done? " + future.isDone());

        //shutdown the executor
        executor.shutdown();
    }
}
