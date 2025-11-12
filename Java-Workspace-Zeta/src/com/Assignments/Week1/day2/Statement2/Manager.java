package com.Assignments.Week1.day2.Statement2;

public class Manager extends Employee {
    public Manager(int employeeId, String name, double salary) {
        super(employeeId, name, salary);
    }

    @Override
    double calculateBonus() {
        return salary * 0.30;
    }
}
