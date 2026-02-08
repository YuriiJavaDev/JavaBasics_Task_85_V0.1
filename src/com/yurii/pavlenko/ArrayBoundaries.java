package com.yurii.pavlenko;

/**
 * ArrayBoundaries: Demonstrates targeted element manipulation
 * using calculations for the start, middle, and end of a large array.
 */
public class ArrayBoundaries {
    public static void main(String[] args) {
        // Initialize an array of size n = 50
        int n = 50;
        int[] data = new int[n];

        // Assign value 10 to the first element
        data[0] = 10;

        // Assign value 20 to the last element (index n-1)
        data[n - 1] = 20;

        // Assign the sum of first and last to the middle element (index n/2)
        // For n=50, n/2 is index 25
        data[n / 2] = data[0] + data[n - 1];

        // Display the results
        System.out.println("First element (index 0): " + data[0]);
        System.out.println("Last element (index " + (n - 1) + "): " + data[n - 1]);
        System.out.println("Middle element (index " + (n / 2) + "): " + data[n / 2]);
    }
}