package com.DaywiseCode.Week2.Day6.reentrantLocks;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private double balance;
    private final ReentrantLock lock = new ReentrantLock();

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // Withdraw method with lock
    public void withdraw(String customer, double amount) {
        lock.lock(); // Acquire the lock
        try {
            System.out.println(customer + " is trying to withdraw " + amount);

            if(balance>=amount) {
                System.out.println(customer + " is withdrawing " + amount);
                balance -= amount;

                try {
                    // Simulate processing time
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println(customer + " completed withdrawl. Remaining balance: " + balance);
            } else {
                System.out.println(customer + " cannot withdraw " + amount + ". Insufficient funds.");
            }
        } finally {
            lock.unlock(); // Release the lock (must always be in finally block)
        }
    }
}
