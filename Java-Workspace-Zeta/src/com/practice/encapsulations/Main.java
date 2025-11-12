package com.practice.encapsulations;

class Employee {
    private int id;
    private String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setId(5);
        emp.setName("Soumya");

        System.out.println("Employee id is : " + emp.getId());
        System.out.println("Employee name is : " + emp.getName());
    }
}
