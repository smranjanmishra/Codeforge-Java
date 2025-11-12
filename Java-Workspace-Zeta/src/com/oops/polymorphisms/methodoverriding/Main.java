package com.oops.polymorphisms.methodoverriding;

public class Main {
    public static void main(String[] args) {
        Deer deer = new Deer();
        deer.eat();
    }
}

class Amimal {
    void eat() {
        System.out.println("Eat anything");
    }
}

class Deer extends Amimal {
//    @Override
    void eat() {
        System.out.println("Eat grass only");
    }
}