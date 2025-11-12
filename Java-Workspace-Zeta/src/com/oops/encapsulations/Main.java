package com.oops.encapsulations;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Soumya", 22, "SDE");
        System.out.println(person.getAge());
        System.out.println(person.getName());
        System.out.println(person.getDesg());
    }
}
