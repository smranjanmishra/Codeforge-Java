package com.DaywiseCode.Week1.Day3.Threads;

public class DepartmentMain {
    public static void main(String[] args) {
        Department dept1 = new Department("HR");
        Department dept2 = new Department("Logistics");
        Department dept3 = new Department("Engineers");

        dept1.setName("HR department Thread");
        dept2.setName("Logistics department thread");
        dept3.setName("It thread started");

        dept1.start();
        dept2.start();
        dept3.start();
    }
}
