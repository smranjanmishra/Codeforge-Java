package com.DaywiseCode.Week2.Day6.treeset;
import java.util.Comparator;

public class SalaryComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee emp1, Employee emp2) {
//        return Float.compare(emp1.getSalary(), emp2.getSalary()); // no duplicate salaries would be printed
        // will put duplicate salaries also
        if(emp1.getSalary() > emp2.getSalary()){
            return 1;
        } else {
            return -1;
        }
        // will not put duplicate salaries
//        if(emp1.getSalary() > emp2.getSalary()){
//            return 1;
//        } else if{
//            return 0;
//        } else {
//            return -1;
//        }
    }
}
