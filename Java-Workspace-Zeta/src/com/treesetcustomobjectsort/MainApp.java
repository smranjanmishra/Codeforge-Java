package com.treesetcustomobjectsort;

import java.util.TreeSet;

public class MainApp {
    public static void main(String[] args) {
        TreeSet<Employee> nameComp = new TreeSet<Employee>(new NameComparator());

        nameComp.add(new Employee("Soumya", 3000));
        nameComp.add(new Employee("Amit", 2000));
        nameComp.add(new Employee("Gupta", 4000));
        nameComp.add(new Employee("Bansal", 5000));
        nameComp.add(new Employee("Sagar", 6000));
        System.out.println("Name wise sorted list");

        for(Employee e : nameComp) {
            System.out.println(e);
        }

        System.out.println("Salary in $ wise sorted list");
        TreeSet<Employee> salaryComp = new TreeSet<>(new SalaryComparator());
        salaryComp.add(new Employee("Soumya", 30000));
        salaryComp.add(new Employee("Amit", 40000));
        salaryComp.add(new Employee("Devansh", 50000));
        salaryComp.add(new Employee("Bansal", 70000));
        salaryComp.add(new Employee("Sagar", 60000));

        for (Employee emp : salaryComp) {
            System.out.println(emp);
        }

    }
}
