package com.CollectionFramework.Collection.Set;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetIterator {
    public static void main(String[] args) {
        HashSet<String> langset = new HashSet<>();
        langset.add("Java");
        langset.add("Python");
        langset.add("CPP");
        System.out.println("HashCode of Object CPP " + "CPP".hashCode());

        Iterator itr = langset.iterator();
        while (itr.hasNext()) {   // is next object available ? true : false
            System.out.println(itr.next()); // if object is available in the iterator then get it
        }
    }
}
