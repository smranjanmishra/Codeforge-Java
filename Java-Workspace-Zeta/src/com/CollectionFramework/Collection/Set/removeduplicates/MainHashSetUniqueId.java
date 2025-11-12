package com.CollectionFramework.Collection.Set.removeduplicates;

import java.util.HashSet;
import java.util.Set;

public class MainHashSetUniqueId {
    public static void main(String[] args) {
        Set<Employee> employeeSet = new HashSet<Employee>();

        employeeSet.add(new Employee(100, "Soumya"));
        employeeSet.add(new Employee(101, "Mishra"));

        employeeSet.add(new Employee(100, "Soumya"));
        employeeSet.add(new Employee(101, "Mishra"));

        for (Employee emp : employeeSet) {
            System.out.println(emp.getId());
            System.out.println(emp.getName());
            System.out.println(emp.hashCode());
        }
    }
}
