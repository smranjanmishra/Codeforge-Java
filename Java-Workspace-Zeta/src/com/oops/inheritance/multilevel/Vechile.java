package com.oops.inheritance.multilevel;

public class Vechile {
    public static void main(String[] args) {
        Scooty scooty = new Scooty();
        scooty.speed();
        System.out.println(scooty.decSpeed());
        scooty.moreDecSpeed();
    }
}

class Car {
    void speed() {
        System.out.println("Car have high speed");
    }
}

class Motor extends Car {
    String decSpeed() {
        return "Motor have less speed";
    }
}

class Scooty extends Motor {
    void moreDecSpeed() {
        System.out.println("Scooty have minimal speed");
    }
}