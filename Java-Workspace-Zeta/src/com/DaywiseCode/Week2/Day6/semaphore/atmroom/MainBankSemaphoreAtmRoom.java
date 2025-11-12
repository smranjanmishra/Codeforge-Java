package com.DaywiseCode.Week2.Day6.semaphore.atmroom;

import java.util.concurrent.Semaphore;

public class MainBankSemaphoreAtmRoom {
    public static void main(String[] args) {

        Semaphore atmMachines = new Semaphore(2); // only 2 ATMs available

        Thread prerna = new Thread(new AtmRoom("Customer-1 - Prerna", atmMachines));
        Thread aadvik = new Thread(new AtmRoom("Customer-2 - Aadvik", atmMachines));
        Thread chidvilas = new Thread(new AtmRoom("Customer-3 - Chidvilas", atmMachines));
        Thread vismaya = new Thread(new AtmRoom("Customer-4 - Vismaya", atmMachines));

        prerna.start();
        aadvik.start();
        chidvilas.start();
        vismaya.start();
    }
}
