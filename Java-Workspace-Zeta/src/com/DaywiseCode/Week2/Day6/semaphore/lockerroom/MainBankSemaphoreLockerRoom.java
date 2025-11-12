package com.DaywiseCode.Week2.Day6.semaphore.lockerroom;

import java.util.concurrent.Semaphore;

public class MainBankSemaphoreLockerRoom {
    public static void main(String[] args) {

        Semaphore lockerSemaphore = new Semaphore(1); // only 1 locker available

        Thread prerna = new Thread(new LockerRoom("Customer-1 - Prerna", lockerSemaphore));
        Thread aadvik = new Thread(new LockerRoom("Customer-2 - Aadvik", lockerSemaphore));
        Thread chidvilas = new Thread(new LockerRoom("Customer-3 - Chidvilas", lockerSemaphore));
        Thread vismaya = new Thread(new LockerRoom("Customer-4 - Vismaya", lockerSemaphore));

        prerna.start();
        aadvik.start();
        chidvilas.start();
        vismaya.start();
    }
}
