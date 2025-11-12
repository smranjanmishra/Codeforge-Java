package com.CollectionFramework.Collection.Set.removeduplicates;

public class Employee {
    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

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

    public int hashCode() {
        return this.id;
    }

    public boolean equals(Object obj) {
        Employee employee = (Employee) obj;  // reference casting
        if(employee.getId() == this.id) {  // employee is previous object this is current object
            return true;   // hash code are same, hence no duplicate object is created
        }
        else {
            return false;  // unique object is created
        }
    }
}
