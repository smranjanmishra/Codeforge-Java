package com.practice.abstraction;

abstract class Vechile {
    abstract void accelerate();
    abstract void brake();

    void startEngine() {
        System.out.println("Engine started!");
    }
}

class Car extends Vechile {
    @Override
    void accelerate() {
        System.out.println("Car: Pressing gas pedal");
    }

    @Override
    void brake() {
        System.out.println("Car: Applying brakes");
    }
}

public class Main {
    public static void main(String[] args) {
        Vechile myCar = new Car();
        myCar.startEngine();
        myCar.accelerate();
        myCar.brake();
    }
}
