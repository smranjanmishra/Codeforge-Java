package com.DaywiseCode.Week3.Day11.SolidPrinciples.isp;

public class LogisticManager implements ILogisticManager {

    @Override
    public void manageATMRefill() {
        System.out.println("Logistics Manager: ATM has been refilled..!");
    }
}