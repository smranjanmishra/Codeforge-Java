package com.deadlock;

public class MainDeadLock {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread1 is now holding lock1");
                try {
                    Thread.sleep(100);
                }
                catch (InterruptedException e) {

                }
                System.out.println("Thread1 is now waiting for lock2");
                synchronized (lock2) {
                    System.out.println("Thread1 is now Holding lock1 and lock2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread2 holding lock2");
                try {
                    Thread.sleep(100);
                }
                catch (InterruptedException e) {

                }
                System.out.println("Thread2 is now waiting for lock1");
                synchronized (lock1) {
                    System.out.println("Thread2 is now holding lock2 and lock1");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
