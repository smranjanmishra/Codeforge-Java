package ClassWork.Week2.Day6;

public class BankServer extends Thread{
    // volatile flag to ensure visibility  across threads
    private volatile boolean running = true;

    @Override
    public void run(){
        System.out.println("Bank Server started");

        while(running){
            try{
                System.out.println("Processing banking transactions");
                Thread.sleep(1000);
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println("Bank server stopped");
    }

    public void shutdown(){
        running = false;
    }
}
