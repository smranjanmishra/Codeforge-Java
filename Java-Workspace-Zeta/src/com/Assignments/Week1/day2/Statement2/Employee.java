package com.Assignments.Week1.day2.Statement2;

public class Employee {
    int employeeId;
    String name;
    double salary;

    public Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    double calculateBonus() {
        return 0.0;
    }

    void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: ₹" + salary);
        System.out.println("Bonus: ₹" + calculateBonus());
        System.out.println();
    }
}
