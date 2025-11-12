package com.CollectionFramework.Collection.Set;

import java.util.HashSet;

public class HashSetForEach {
    public static void main(String[] args) {
        HashSet<String>  hset = new HashSet<>();
        hset.add("Java");
        hset.add("CPP");
        hset.add("Python");
        hset.add("Go");
        hset.add("Python"); // duplicate

        hset.add("JavaScript"); // add
        hset.add("CPP");  // will not add

        for (String lang : hset) {
            System.out.println(lang);
        }
    }
}
