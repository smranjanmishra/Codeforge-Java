package com.comparable;

import java.util.Arrays;
import java.util.Scanner;

public class EmployeeSetterApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee[] employee = new Employee[4];
        for (int index=0; index<employee.length; index++) {
            System.out.println("Enter Employee " + (index + 1) + " Details");

            int id, age;
            String name;
            System.out.println("Enter employee id ");
            id = sc.nextInt();
            System.out.println("Enter name");
            name = sc.next();
            System.out.println("Enter age ");
            age = sc.nextInt();
            sc.nextLine();

            employee[index] = new Employee(id, age, name);
        }
        Arrays.sort(employee);
        System.out.println("Employee details");
        for(Employee emp : employee) {
            System.out.println(emp.getId() + " " + emp.getId() + " " + emp.getAge());
        }
    }
}
