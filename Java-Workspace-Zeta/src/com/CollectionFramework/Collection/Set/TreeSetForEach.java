package com.CollectionFramework.Collection.Set;

import java.util.TreeSet;

public class TreeSetForEach {
    public static void main(String[] args) {
        TreeSet<String> langSet = new TreeSet<>();
        langSet.add("C");
        langSet.add("Java");
        langSet.add("Cpp");
        langSet.add("Python");
        langSet.add("Go");
        langSet.add("JavaScript");

        for(String lang : langSet) {
            System.out.println(lang);
        }
    }
}
