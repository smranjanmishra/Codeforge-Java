package com.DaywiseCode.Week1.Day5.CollectionFramework;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetAddAll {
    public static void main(String[] args) {
        // create ArrayList
        TreeSet<String> langSet = new TreeSet<String>();

        //add() method without the index parameter
        langSet.add("Java");
        langSet.add("java");
        langSet.add("C++");
        langSet.add("PHP");
        System.out.println(langSet);
        Iterator it = langSet.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
        System.out.println("hashCode of C" + "C".hashCode());
    }
}
