package com.Assignments.Week1.day4;

public class Task implements Runnable {
    private final int taskId;

    public Task(int id) {
        this.taskId = id;
    }

    @Override
    public void run() {
        System.out.println("Task ID: " + taskId + " is being executed by " +
                Thread.currentThread().getName());
        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException itrEx) {
            Thread.currentThread().interrupt();
            System.out.println("Task " + taskId + " was interrupted.");
        }
    }
}
