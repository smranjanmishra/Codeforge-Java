package com.DaywiseCode.Week2.Day6;

public class MainVolatileThread {
    public static void main(String[] args) throws InterruptedException {
        BankServer server = new BankServer();
        server.start();

        // Let the server run for 5 seconds before shutdown
        Thread.sleep(5000);

        System.out.println("Admin sending shutdown signal");
        server.shutdown(); // Gracefully shut down the server
    }
}
