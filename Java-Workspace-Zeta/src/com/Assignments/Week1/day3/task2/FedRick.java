package com.Assignments.Week1.day3.task2;

public class FedRick extends Thread {
    private JointAccount account;

    public FedRick(JointAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            account.withdraw(150);
        }
    }
}
