package com.samcosta.basics;

public class ArraysBasics {

    public static void run() {
        int[] numbers = new int[5];
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;

        System.out.print("Single array with for loop: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        String[] fruits = {"apple", "banana", "cherry"};
        System.out.print("Enhanced for loop: ");
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }
        System.out.println();

        int[][] matrix = {
                {2, 4, 5},
                {3, 4, 7},
                {1, 2, 9}
        };
        System.out.println("Multi-dimensional array (3x3):");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + "\t");
            }
            System.out.println();
        }
    }
}
