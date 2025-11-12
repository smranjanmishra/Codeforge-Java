package ClassWork.Week2.Day7;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.TreeSet;

public class temp {
    public static void main(String[] args) {
        // Collection
//         maintain the insertion order -> List (ArrayList,LinkedList)
//         does not maintain any order -> Set (Hashset )
        HashSet<Integer> set = new HashSet<Integer>();
        ArrayList<Integer> arr = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();
        for(int i=0;i<5;i++){
            arr.add(i);
        }
        for(int i=6;i<10;i++)arr2.add(i);

        set.addAll(arr);
        set.addAll(arr2);
        System.out.println(set.containsAll(arr));
        set.retainAll(arr);

//        for(Integer val : set) System.out.println(val);

        TreeSet<Integer> tset = new TreeSet<>();
        tset.addAll(arr);
        for(Integer val : tset) System.out.println(val);


    }
}
