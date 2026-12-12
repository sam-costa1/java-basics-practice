package com.samcosta.basics;

import java.util.Arrays;

public class ArrayInterviewPrograms {

    public static void run() {
        int[] values = {7, 2, 9, 4, 2, 7, 1};
        System.out.println("Array: " + Arrays.toString(values));
        System.out.println("Smallest: " + smallest(values));
        System.out.println("Largest: " + largest(values));
        System.out.println("Second largest: " + secondLargest(values));
        System.out.println("Bubble sorted: " + Arrays.toString(bubbleSort(values)));
        System.out.println("Reversed: " + Arrays.toString(reverse(values)));
        System.out.print("Duplicates: ");
        printDuplicates(values);

        int[][] matrix = {
                {2, 4, 5},
                {3, 0, 7},
                {1, 2, 9}
        };
        System.out.println("Smallest in matrix, then largest in its column: "
                + largestInColumnOfSmallest(matrix));
    }

    public static int smallest(int[] array) {
        int min = array[0];
        for (int value : array) {
            if (value < min) {
                min = value;
            }
        }
        return min;
    }

    public static int largest(int[] array) {
        int max = array[0];
        for (int value : array) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    public static int secondLargest(int[] array) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int value : array) {
            if (value > first) {
                second = first;
                first = value;
            } else if (value > second && value != first) {
                second = value;
            }
        }
        return second;
    }

    public static int[] bubbleSort(int[] array) {
        int[] sorted = array.clone();
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                if (sorted[j] > sorted[j + 1]) {
                    int temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        return sorted;
    }

    public static int[] reverse(int[] array) {
        int[] reversed = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            reversed[i] = array[array.length - 1 - i];
        }
        return reversed;
    }

    public static void printDuplicates(int[] array) {
        boolean[] printed = new boolean[array.length];
        for (int i = 0; i < array.length; i++) {
            if (printed[i]) {
                continue;
            }
            boolean duplicate = false;
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    duplicate = true;
                    printed[j] = true;
                }
            }
            if (duplicate) {
                System.out.print(array[i] + " ");
            }
        }
        System.out.println();
    }

    public static int largestInColumnOfSmallest(int[][] matrix) {
        int min = matrix[0][0];
        int minColumn = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] < min) {
                    min = matrix[row][col];
                    minColumn = col;
                }
            }
        }

        int max = matrix[0][minColumn];
        for (int row = 1; row < matrix.length; row++) {
            if (matrix[row][minColumn] > max) {
                max = matrix[row][minColumn];
            }
        }
        return max;
    }
}
