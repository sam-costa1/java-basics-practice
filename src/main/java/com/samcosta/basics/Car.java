package com.samcosta.basics;

public class Car {

    String brand;
    String model;
    int speed;

    public void accelerate(int amount) {
        speed = speed + amount;
    }

    public void brake() {
        speed = 0;
    }

    public String describe() {
        return brand + " " + model + " running at " + speed + " km/h";
    }
}
