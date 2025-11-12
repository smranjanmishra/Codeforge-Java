package com.Assignments.Week1.day4;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ConCurrencyAssignment {
    public static void main(String[] args) {
        // Creating a fixed thread pool of 3 threads
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Will now submit 5 tasks
        for (int i = 1; i <= 5; i++) {
            Task task = new Task(i);
            executor.submit(task);
        }
        executor.shutdown();
        System.out.println("All tasks have been submitted");
    }
}
