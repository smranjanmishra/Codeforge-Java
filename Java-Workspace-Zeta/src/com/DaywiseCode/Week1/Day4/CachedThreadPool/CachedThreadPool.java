package com.DaywiseCode.Week1.Day4.CachedThreadPool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPool {
    public static void main(String[] args) {
        // create a cached thread pool
        ExecutorService executor = Executors.newCachedThreadPool();

        // submit multiple short-lived tasks
        for(int counter = 1; counter<= 5; counter++){
            final int taskId = counter;
            executor.submit(()->{ // lambda expression - code without method name
                // code is parameter to submit() method
                System.out.println("Task " + taskId + " executed by " + Thread.currentThread().getName());
                try{
                    Thread.sleep(1000); //similuate some work
                } catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            });
        }

        //shutdown executor
        executor.shutdown();

    }
}
