package com.lambdaexpressionapps.singlethreadexecutor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExecutor {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        for (int counter=1; counter<=5; counter++) {
            final int taskId = counter;
            executor.submit(() -> {        // on the flow
                System.out.println("Task " + taskId + " Executed by " +
                        Thread.currentThread().getName());

                try {
                    Thread.sleep(500);
                }
                catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                finally {
                    executor.shutdown();
                }
            });
        }
//        executor.shutdown();
    }
}
