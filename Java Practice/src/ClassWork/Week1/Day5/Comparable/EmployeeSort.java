package ClassWork.Week1.Day5.Comparable;
import ClassWork.Week1.Day5.Comparator.AgeComparator;

import java.util.Arrays;
import java.util.Scanner;

public class EmployeeSort {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Employee[] employees = new Employee[2];
        // create object and store in array
        for(int index=0;index< employees.length;index++){
            System.out.println("Enter Employee " + (index+1) + " Details");
            int id,age;
            String name;
            System.out.println("Enter employee id");
            id = scnr.nextInt();
            System.out.println("Enter Name");
            name = scnr.next();
            System.out.println("Enter age");
            age = scnr.nextInt();
            scnr.nextLine();
            employees[index] = new Employee(id,name,age);
        }

        Arrays.sort(employees,new AgeComparator());
//        Arrays.sort(employees);
        System.out.println("Employee Details");
        for(Employee employee : employees){
            System.out.println(employee.toString());
        }
    }
}
