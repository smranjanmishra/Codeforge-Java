package com.withjoin;

public class BankTransction extends Thread {
    private String transctionName;

    public BankTransction(String transctionName) {
        this.transctionName = transctionName;
    }

    @Override
    public void run() {
        System.out.println(transctionName + " started...");
        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e) {
            System.out.println(transctionName + " interrupted ..");
        }
        System.out.println(transctionName + "Have completed");
    }
}
