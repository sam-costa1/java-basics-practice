package com.samcosta.basics;

public class ClassesAndObjects {

    public static void run() {
        Car first = new Car();
        first.brand = "Toyota";
        first.model = "Corolla";
        first.accelerate(60);

        Car second = new Car();
        second.brand = "Honda";
        second.model = "Civic";
        second.accelerate(40);
        second.accelerate(30);

        System.out.println(first.describe());
        System.out.println(second.describe());

        second.brake();
        System.out.println("After braking: " + second.describe());
    }
}
