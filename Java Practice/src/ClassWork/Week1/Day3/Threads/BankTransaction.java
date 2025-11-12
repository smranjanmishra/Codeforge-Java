package ClassWork.Week1.Day3.Threads;

import java.sql.SQLOutput;

public class BankTransaction extends Thread {
    private String transactionName;

    public BankTransaction(String transactionName) {
        this.transactionName = transactionName;
    }

    @Override
    public void run(){
        System.out.println(transactionName + " started... using " + getName() );
        try{
            Thread.sleep(2000);
        } catch (InterruptedException e){
            System.out.println(transactionName + " interrupted.");
        }
        System.out.println(transactionName + " completed");
    }

}
