package ClassWork.Week2.Day6;

import ClassWork.Week1.Day5.Comparable.Employee;

import java.util.Comparator;

public class NameComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee emp1,Employee emp2){
        if(emp1.getAge() > emp2.getAge()){
            return 1;
        }
        else return -1;
    }
}
