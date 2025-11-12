package ClassWork.Week1.Day3.Threads;

import java.util.TreeMap;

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
            queue.put(i++);//synchronize method
        }
    }

}
