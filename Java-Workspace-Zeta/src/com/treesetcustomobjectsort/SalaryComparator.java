package com.treesetcustomobjectsort;

import java.util.Comparator;

public class SalaryComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee emp1, Employee emp2) {
        if(emp1.getSalary() > emp2.getSalary()) {
            return 1;
        }
        else {
            return -1;
        }
    }
}
