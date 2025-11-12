package com.practice.abstraction.object;

public class ObjectPractice {
    private String name;
    private double salary;

    public ObjectPractice(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee name is : " + name);
        System.out.println("Employee salary is : " + salary);
    }

    public static void main(String[] args) {
        ObjectPractice objp = new ObjectPractice("Soumya", 208203);
        objp.displayDetails();
    }
}
