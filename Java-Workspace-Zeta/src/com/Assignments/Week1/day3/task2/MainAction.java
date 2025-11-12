package com.Assignments.Week1.day3.task2;

public class MainAction {
    public static void main(String[] args) {
        System.out.println("Joint Account Interaction");
        JointAccount account = new JointAccount();
        Nesha nesha = new Nesha(account);
        FedRick fedrick = new FedRick(account);

        nesha.start();
        fedrick.start();
    }
}
