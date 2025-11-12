package com.CollectionFramework.Collection.Set;

import java.util.TreeSet;

public class TreeSetAddAll {
    public static void main(String[] args) {
        TreeSet<String> langSet = new TreeSet<>();
        langSet.add("Java");
        langSet.add("Cpp");
        langSet.add("Python");
        System.out.println("TreeSet : " + langSet);

        TreeSet<String> langSet2 = new TreeSet<>();
        langSet2.add("Node JS");
        langSet2.add("Angular JS");
        langSet2.add("node js");
        System.out.println("TreeSet : " + langSet2);

        System.out.println("Adding langset2 to langset");
        langSet.addAll(langSet2);
        System.out.println("Lang list after updation : " + langSet);
    }
}
