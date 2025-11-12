package ClassWork.Week1.Day3.Threads;

public class Consumer extends Thread{
    Queue queue;
    Consumer(Queue queue){
        this.queue = queue;
        new Thread(this,"Consumer").start();
    }
    @Override
    public void run(){
        while(true){
            queue.get();//synchronized method
        }
    }
}
