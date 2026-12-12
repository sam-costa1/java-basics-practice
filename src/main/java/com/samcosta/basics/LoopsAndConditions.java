package com.samcosta.basics;

public class LoopsAndConditions {

    public static void run() {
        System.out.print("for loop 1..5: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("while loop countdown: ");
        int count = 5;
        while (count > 0) {
            System.out.print(count + " ");
            count--;
        }
        System.out.println();

        System.out.print("do-while runs at least once: ");
        int n = 10;
        do {
            System.out.print(n + " ");
            n++;
        } while (n < 10);
        System.out.println();

        System.out.print("Even numbers up to 20, stop at 14 (continue/break): ");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                continue;
            }
            if (i > 14) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        int score = 82;
        if (score >= 90) {
            System.out.println("Score " + score + ": grade A");
        } else if (score >= 75) {
            System.out.println("Score " + score + ": grade B");
        } else {
            System.out.println("Score " + score + ": grade C");
        }

        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Day " + day + ": Monday");
                break;
            case 2:
                System.out.println("Day " + day + ": Tuesday");
                break;
            case 3:
                System.out.println("Day " + day + ": Wednesday");
                break;
            default:
                System.out.println("Day " + day + ": Another day");
        }
    }
}
