package com.DaywiseCode.Week2.Day6.treeset;


import java.util.TreeSet;

public class MainApp {
    public static void main(String a[]) {
        //By using name comparator (String comparison)
        TreeSet<Employee> nameComp =  new TreeSet<Employee>(new NameComparator());

        nameComp.add(new Employee("Vismaya", 3000));
        nameComp.add(new Employee("Prerna", 6000));
        nameComp.add(new Employee("Aarit", 2000));
        nameComp.add(new Employee("Sarthak", 2400));
        nameComp.add(new Employee("Arit", 2000));
        nameComp.add(new Employee("Arit", 1000));
        System.out.println("Name wise sorted list: ");

        for (Employee e: nameComp) {
            System.out.println(e);
        }
        System.out.println("Salary in $ wise sorted list: ");
        //By using salary comparator (int comparison)
        TreeSet<Employee> salComparator = new TreeSet<>(new SalaryComparator());
        salComparator.add(new Employee("Vismaya", 3000));
        salComparator.add(new Employee("Prerna", 6000));
        salComparator.add(new Employee("Aarit", 2000));
        salComparator.add(new Employee("Sarthak", 2000));

        for (Employee emp: salComparator) {
            System.out.println(emp);
        }
    }
}
