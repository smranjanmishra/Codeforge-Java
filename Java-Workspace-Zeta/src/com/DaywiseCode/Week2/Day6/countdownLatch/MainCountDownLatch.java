package com.DaywiseCode.Week2.Day6.countdownLatch;
import java.util.concurrent.CountDownLatch;

public class MainCountDownLatch {
    public static void main(String[] args) {
        int numberOfCashiers = 3;
        CountDownLatch latch = new CountDownLatch(numberOfCashiers);

        // Create cashier threads
        Thread aarush = new Thread(new Cashier("Cashier 1 - Aarush", latch));
        Thread ronay = new Thread(new Cashier("Cashier 2 - Ronay", latch));
        Thread saanvika = new Thread(new Cashier("Cashier 3 - Saanvika", latch));

        // Start cashier threads
        aarush.start();
        ronay.start();
        saanvika.start();

        System.out.println("Bank manager is waiting for all the cashiers to finish...");

        try {
            latch.await(); // Manager waits until count reaches 0
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All cashiers are done. Bank Manager is locking the branch and leaving.");
    }
}
