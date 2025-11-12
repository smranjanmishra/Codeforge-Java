package com.DaywiseCode.Week2.Day6;

public class BankServer extends Thread{
    private volatile boolean running = true;

    @Override
    public void run() {
        System.out.println("Bank Server started");

        while (running) {
            try {
                System.out.println("Processing banking transactions");
                Thread.sleep(1000); // Simulate transaction processing
            } catch (InterruptedException e) {
                System.out.println("Server interrupted.");
                break;
            }
        }
        System.out.println("Bank server stopped");
    }

    public void shutdown() {
        running = false; // Flag for graceful shutdown
        this.interrupt(); // Interrupt the thread if it's blocked in sleep
    }
}
