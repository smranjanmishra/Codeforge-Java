package com.DaywiseCode.Week2.Day6.treeset;

public class Employee {
    public Employee(String name, float salary) {
        super();
        this.name = name;
        this.salary = salary;
    }
    private String name;
    private float salary;

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
