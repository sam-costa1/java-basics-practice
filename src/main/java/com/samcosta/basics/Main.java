package com.samcosta.basics;

public class Main {

    public static void main(String[] args) {
        section("Classes and Objects");
        ClassesAndObjects.run();

        section("Loops and Conditions");
        LoopsAndConditions.run();

        section("Loop and Condition Interview Exercises");
        LoopInterviewExercises.run();

        section("Arrays - Single and Multi-Dimensional");
        ArraysBasics.run();

        section("Array Interview Programs");
        ArrayInterviewPrograms.run();

        section("Strings and String Methods");
        StringsBasics.run();
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("===== " + title + " =====");
    }
}
