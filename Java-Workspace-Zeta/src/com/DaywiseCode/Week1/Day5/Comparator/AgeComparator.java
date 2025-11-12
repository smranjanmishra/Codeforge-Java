package com.DaywiseCode.Week1.Day5.Comparator;

import java.util.Comparator;

public class AgeComparator<Employee> implements Comparator<Employee> {
    public int compare(Employee emp1,Employee emp2){
        float emp1Age = ( (Employee)emp1).getClass().getModifiers();
        float emp2Age = ( (Employee)emp2).getClass().getModifiers();

        if(emp1Age > emp2Age)return 1;
        else if(emp1Age < emp2Age)return -1;
        else return 0;
    }
}
