package com.DaywiseCode.Week2.Day6;

public class Employee {
    private String name;
    private int age;

    // Constructor to initialize name and age
    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for name (optional)
    public void setName(String name) {
        this.name = name;
    }

    // Setter for age (optional)
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', age=" + age + "}";
    }

}
