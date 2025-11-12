package com.DaywiseCode.Week1.Day5.CollectionFramework;

import java.util.HashSet;
import java.util.Iterator;

public class HashsetIterator {
    public static void main(String[] args) {

        HashSet<String> langSet = new HashSet<String>(); // unordered collection

        // adding method without the index parameter
        langSet.add("Java");
        langSet.add("C");
        langSet.add("Python");
        langSet.add("Javascript");


        for(String lang : langSet){
            System.out.println(lang);
        }


        // traverisng using iterator
        System.out.println("traversing using iterator .....");
        Iterator itr = langSet.iterator();
        while(itr.hasNext()){ // is next object available ? true / false
            System.out.println(itr.next()); // if object available in the iterator - get it
        }


    }
}
