package com.DaywiseCode.Week1.Day5.CollectionFramework;

import java.util.HashSet;
import java.util.Set;

public class MainHashSet {
    public static void main(String[] args) {
        // todo auto generated method stub
        Set<Employee> employeeSet = new HashSet<Employee>();

        employeeSet.add(new Employee(1001,"Alice"));
        employeeSet.add(new Employee(1002,"Bob"));

        // add duplicates
        employeeSet.add(new Employee(1001,"Alice"));
        employeeSet.add(new Employee(1002,"Bob"));

        for(Employee emp : employeeSet){
            System.out.println(emp.toString());
            System.out.println(emp.hashCode());
        }
    }
}
