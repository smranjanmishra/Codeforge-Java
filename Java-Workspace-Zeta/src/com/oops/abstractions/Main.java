package com.oops.abstractions;

public class Main {
    public static void main(String[] args) {
        Horse horse = new Horse();
        horse.walk();
        horse.eat();
        System.out.println(horse.color);

//        Chicken chicken = new Chicken();
//        chicken.walk();
//        chicken.eat();
    }
}

abstract class Animal {
    String  color;

    Animal() {
        color = "brown";
    }

    void eat() {
        System.out.println("animal eats");
    }

    abstract void walk();
}

class Horse extends Animal {

    void changeColor() {
        color = "dark brown";
    }
    void walk() {
        System.out.println("Horse eat grass");
    }
}

class Chicken extends Animal {

    void changeColor() {
        color = "white";
    }
    void walk() {
        System.out.println("Chicken have 2 legs");
    }
}
