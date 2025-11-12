package com.DaywiseCode.Week1.Day5.CollectionFramework;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListLanguage {
    public static void main(String[] args) {
        //create arraylist
        ArrayList<String> langList = new ArrayList<String>();

        // add elements to arraylist

        langList.add("C");
        langList.add("Java");
        langList.add("Python");
        langList.add("Go");
        langList.add("RUST");
        langList.add("Javascript");

        System.out.println("Before sorting.............");
        for(String lang : langList){
            System.out.println(lang);
        }

        System.out.println("After sorting..........");
        Collections.sort(langList);

        for(String lang : langList){
            System.out.println(lang);
        }


        // Integer arrayList
        ArrayList<Integer> arr = new ArrayList<Integer>(Arrays.asList(1,2,3,4));

        System.out.println(arr.get(1));
        arr.remove(Integer.valueOf(2));
        for(Integer val : arr) System.out.print(val + " ");
        System.out.println();

        System.out.println("printing from iterator......");
        // Iterators
        Iterator<String> itr = langList.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }

    }

}
