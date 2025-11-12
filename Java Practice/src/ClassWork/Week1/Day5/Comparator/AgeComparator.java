package ClassWork.Week1.Day5.Comparator;

import ClassWork.Week1.Day5.Comparable.Employee;

import java.util.Comparator;

public class AgeComparator implements Comparator<Employee> {
    public int compare(Employee emp1,Employee emp2){
        float emp1Age = ( (Employee)emp1).getAge();
        float emp2Age = ( (Employee)emp2).getAge();

        if(emp1Age > emp2Age)return 1;
        else if(emp1Age < emp2Age)return -1;
        else return 0;
    }
}
