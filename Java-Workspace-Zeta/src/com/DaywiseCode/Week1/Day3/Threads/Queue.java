package com.DaywiseCode.Week1.Day3.Threads;

public class Queue {
    int n;
    boolean isLocked = false;

    public synchronized void put(int n){
        // wait until lock is not free
        if(isLocked)
            try{
                wait();
            } catch (InterruptedException e){
                System.out.println("InterruptedException caught");
            }
        this.n =n;
        // lock it and use it
        isLocked = true;
        if(n<=5){
            System.out.println("Producer Manufactured product : " + n);
        }
        else{
            System.exit(0);
        }
        // release the lock
        notify();
    }

    // used by consumer to consumer products
    public synchronized int get(){
        if(!isLocked){
            try{
                wait();
            }catch (InterruptedException e){
                System.out.println("InterruptionException Caught");
            }
        }
        if(n<=5){
            System.out.println("Consumer purchased product :" + n);
        }
        else System.exit(0);

        isLocked = false;
        notify();
        return n;
    }

}