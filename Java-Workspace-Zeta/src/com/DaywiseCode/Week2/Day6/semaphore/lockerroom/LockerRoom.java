package com.DaywiseCode.Week2.Day6.semaphore.lockerroom;

import java.util.concurrent.Semaphore;

public class LockerRoom implements Runnable {
    private String customerName;
    private Semaphore lockerSemaphore;

    public LockerRoom(String customerName, Semaphore lockerSemaphore) {
        this.customerName = customerName;
        this.lockerSemaphore = lockerSemaphore;
    }

    @Override
    public void run() {
        try {
            System.out.println(customerName + " is trying to access the locker...");

            // Acquire permit (if available, otherwise wait)
            lockerSemaphore.acquire();
            System.out.println(customerName + " is using the locker...");

            //Simulate transaction
            Thread.sleep(2000);
            System.out.println(customerName + " has finished the transaction and left the locker.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // Release permit so other customers can use
            lockerSemaphore.release();
        }
    }
}
