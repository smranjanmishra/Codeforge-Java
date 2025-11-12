package com.oops.inheritance.singlelevel;


public class SingleLevel {
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.bark();
        System.out.println(cat.sounds());
        cat.sleep();
    }
}

class Animal {
    String name;
    String tyoe;

    void bark() {
        System.out.println("Barking");
    }
    void sleep() {
        System.out.println("Sleeping");
    }
}

class Cat extends Animal {
    String sounds() {
        return "meow meow";
    }
}