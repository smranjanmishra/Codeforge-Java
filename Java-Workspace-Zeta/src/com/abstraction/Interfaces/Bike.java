package com.abstraction.Interfaces;

public class Bike implements IVechile {
    int gear;
    int speed;

    @Override
    public void changeGear(int newGear) {
        gear = newGear;
    }

    @Override
    public void speedUp(int increment) {
        speed += increment;
    }

    @Override
    public void applyBreaks(int decrement) {
        System.out.println("We are decrementing the Speed and Gear also by use the break");
        speed -= decrement;
    }

    public void printStates() {
        System.out.println("Printing the speed" + speed+ " and" +  "which gear it is :" + gear);
    }
}
