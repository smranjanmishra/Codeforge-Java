package com.DaywiseCode.Week1.Day3.Threads;

import java.util.Queue;

public class Consumer extends Thread{
    Queue queue;
    Consumer(Queue queue){
        this.queue = queue;
        new Thread(this,"Consumer").start();
    }
    @Override
    public void run(){
        while(true){
            queue.getClass();//synchronized method
        }
    }
}
