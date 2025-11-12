package ClassWork.Week2.Day8.logging;

public class MainLogging {
    public static void main(String[] args) {
        TransactionService ts = new TransactionService();
        ts.transfer("Savings" , "Current" , 124.45);
    }
}
