package com.DaywiseCode.Week2.Day6.reentrantLocks;
public class MainReentrantLock {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000); // Initial balance

        // Multiple customers trying to withdraw at the same time
        Thread amar = new Thread(new Customer(account, "Customer 1 - Amar"));
        Thread akbar = new Thread(new Customer(account, "Customer 2 - Akbar"));
        Thread anthony = new Thread(new Customer(account, "Customer 3 - Anthony"));

        // All three customers are anticipating the balance to be 1000, without knowing that other
        // customers are also trying to withdraw. Ensures perfect banking transaction.
        amar.start();
        akbar.start();
        anthony.start();
    }
}
