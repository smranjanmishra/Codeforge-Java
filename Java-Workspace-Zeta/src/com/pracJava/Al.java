package com.pracJava;

import java.util.ArrayList;
import java.util.List;

public class Al {
    public static void main(String[] args) {
        List<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);

        List<Integer> al2 = new ArrayList<>();
        al2.add(30);
        al2.add(40);
        al2.add(50);

        System.out.println(al);
//        System.out.println(al.contains(30));
//        System.out.println(al.remove(1));
//        System.out.println(al);
//        al.add(1, 20);
//        System.out.println(al);

        System.out.println(al2);

//        al.addAll(al2);
//        System.out.println(al);
//        al.removeAll(al2);
//        System.out.println(al);

        al.retainAll(al2);
        System.out.println(al);
    }
}
