package com.CollectionFramework.Collection.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListLanguage {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(123);
        arrayList.add(345);
        arrayList.add(209);
        arrayList.add(455);
        arrayList.add(209);
        arrayList.add(383);

        System.out.println("Before language all sorting");

        arrayList.remove(2);

        System.out.println("After removing 209:");
        for (int al : arrayList) {
            System.out.println(al);
        }

        // Using for-each loop
        for (int al : arrayList) {
            System.out.println(al);
        }

        // Using indices
        for(int index=0; index<arrayList.size(); index++) {
            System.out.println(arrayList.get(index));
        }

        Collections.sort(arrayList);
        System.out.println("After list sorting");
        for (Integer lang : arrayList) {
            System.out.println(lang);
        }

        Iterator<Integer> itr = arrayList.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}