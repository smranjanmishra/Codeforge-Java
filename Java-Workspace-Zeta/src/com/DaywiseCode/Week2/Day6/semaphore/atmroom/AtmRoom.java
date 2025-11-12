package com.DaywiseCode.Week2.Day6.semaphore.atmroom;

import java.util.concurrent.Semaphore;

public class AtmRoom implements Runnable {
    private String customerName;
    private Semaphore atmSemaphore;

    public AtmRoom(String customerName, Semaphore atmSemaphore) {
        this.customerName = customerName;
        this.atmSemaphore = atmSemaphore;
    }

    @Override
    public void run() {
        try {
            System.out.println(customerName + " is trying to access the ATM...");

            // Acquire permit (if available, otherwise wait)
            atmSemaphore.acquire();
            System.out.println(customerName + " is using the ATM...");

            //Simulate transaction
            Thread.sleep(2000);
            System.out.println(customerName + " has finished the transaction and left the ATM.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // Release permit so other customers can use
            atmSemaphore.release();
        }
    }
}
