package com.Assignments.Week1.day3.task2;

public class Nesha extends Thread {
    private JointAccount account;

    public Nesha(JointAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            account.deposit(200);
        }
    }
}
