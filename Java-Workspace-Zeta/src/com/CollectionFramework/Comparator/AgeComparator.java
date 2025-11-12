package com.CollectionFramework.Comparator;

import java.util.Comparator;

public class AgeComparator implements Comparator {

    public int compare(Object emp1, Object emp2) {
        float emp1Age = ((Employee)emp1).getAge();
        float emp2Age = ((Employee)emp1).getAge();

        if(emp1Age > emp2Age) {
            return 1;
        } else if (emp1Age < emp2Age) {
            return -1;
        }
        else {
            return 0;
        }
    }

}
