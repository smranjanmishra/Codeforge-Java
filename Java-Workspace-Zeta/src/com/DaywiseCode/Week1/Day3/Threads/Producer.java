package com.DaywiseCode.Week1.Day3.Threads;

import java.util.Queue;

public class Producer  extends Thread {
    Queue queue;
    Producer(Queue queue){
        this.queue = queue;
        new Thread(this,"Producer").start();
    }
    @Override
    public void run(){
        int i = 1;
        while(true){
            queue.peek();//synchronize method
        }
    }

}
