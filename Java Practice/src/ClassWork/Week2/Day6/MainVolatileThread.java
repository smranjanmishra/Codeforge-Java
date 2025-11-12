package ClassWork.Week2.Day6;

public class MainVolatileThread {
    public static void main(String[] args) throws InterruptedException{
        BankServer server = new BankServer();
        server.start();

        // let the server run for 5 seconds prior to shutdown
        Thread.sleep(5000);

        System.out.println("admin sending shoutdown signal");
        server.shutdown();
    }
}
