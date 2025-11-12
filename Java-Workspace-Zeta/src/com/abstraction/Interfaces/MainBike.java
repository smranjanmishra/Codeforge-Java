package com.abstraction.Interfaces;

public class MainBike {
    public static void main(String[] args) {
        IVechile bike = new Bike();
        bike.changeGear(3);
        bike.speedUp(50);
        bike.applyBreaks(2);
        ((Bike) bike).printStates();
    }
}
