package com.samcosta.basics;

public class LoopInterviewExercises {

    public static void run() {
        System.out.println("Is 29 prime? " + isPrime(29));
        System.out.println("Is 30 prime? " + isPrime(30));
        System.out.println("Fibonacci (10 terms): " + fibonacci(10));
        System.out.println("Reverse of 12345: " + reverseNumber(12345));
        System.out.println("Factorial of 5: " + factorial(5));
        System.out.println("Sum of digits of 9875: " + sumOfDigits(9875));

        System.out.println("Number triangle:");
        printNumberTriangle(4);

        System.out.println("Star pyramid:");
        printStarPyramid(4);
    }

    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static String fibonacci(int terms) {
        StringBuilder result = new StringBuilder();
        int a = 0;
        int b = 1;
        for (int i = 0; i < terms; i++) {
            result.append(a).append(" ");
            int next = a + b;
            a = b;
            b = next;
        }
        return result.toString().trim();
    }

    public static int reverseNumber(int number) {
        int reversed = 0;
        while (number != 0) {
            reversed = reversed * 10 + number % 10;
            number = number / 10;
        }
        return reversed;
    }

    public static long factorial(int number) {
        long result = 1;
        for (int i = 2; i <= number; i++) {
            result *= i;
        }
        return result;
    }

    public static int sumOfDigits(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    // 1
    // 2 3
    // 4 5 6
    public static void printNumberTriangle(int rows) {
        int value = 1;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(value + " ");
                value++;
            }
            System.out.println();
        }
    }

    public static void printStarPyramid(int rows) {
        for (int i = 1; i <= rows; i++) {
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= i; star++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
