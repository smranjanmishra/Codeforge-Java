package com.DaywiseCode.Week2.Day6.countdownLatch;
import java.util.concurrent.CountDownLatch;

public class Cashier implements Runnable {
    private String name;
    private CountDownLatch latch;

    public Cashier(String name, CountDownLatch latch) {
        this.name = name;
        this.latch = latch;
    }

    @Override
    public void run() {
        try {
            System.out.println(name + " is finishing the transactions...");
            Thread.sleep(2000); // Simulate work
            System.out.println(name + " has finished.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            latch.countDown(); // Decrease the latch count
        }
    }
}
