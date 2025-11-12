package com.DaywiseCode.Week1.Day5.CollectionFramework;

import java.util.Objects;

public class Employee {
    int id;
    String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // here equals check if object are really same
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Employee)) return false;
        Employee employee = (Employee) o;
        return id == employee.id && Objects.equals(name, employee.name);
    }

    // hashcode is used to store the objects in a bucket(group) ,
    // if hashcode is same 2 or more objects will be stored in same bucket
    // Note : if 2 objects are equal in values but has different hashcode our ordered collections
    // will be storing both the object at different locations and they both will be present in colleciton
    // so in order to customize our equals method we must override the hashcode function as well
    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Object getAge() {
        return null;
    }
}
