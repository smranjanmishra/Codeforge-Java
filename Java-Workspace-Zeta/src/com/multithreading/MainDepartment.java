package com.multithreading;

public class MainDepartment {
    public static void main(String[] args) {
        Department hr = new Department("HR");
        Department it = new Department("IT");
        Department logistic = new Department("LOGISTIC");

        hr.setName("HR Department");
        it.setName("IT Department");
        logistic.setName("Logistics Department");

        hr.start();
        it.start();
        logistic.start();

        System.out.println("Hr Name is : " + hr.getName());
        System.out.println("It Name is : " + it.getName());
        System.out.println("Logistic name is : " + logistic.getName());
    }
}
