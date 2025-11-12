package com.Assignments.Week1.day2.Statement2;

public class SalesPerson extends Employee {
    SalesPerson(int employeeId, String name, double salary) {
        super(employeeId, name, salary);
    }

    @Override
    double calculateBonus() {
        return salary * 0.15;
    }
}
