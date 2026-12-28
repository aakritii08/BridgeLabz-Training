package com.capgemini.training.array.level1practiceprograms;

/**
 * Generates a multiplication table and stores the results in an array.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int tableLimit = 10;
        int[] results = new int[tableLimit];

        // Input number
        System.out.print("Enter a number: ");

        if (!sc.hasNextInt()) {
            System.err.println("Invalid input! Please enter an integer.");
            System.exit(1);
        }

        int number = sc.nextInt();

        // Calculate and store multiplication results
        for (int i = 0; i < results.length; i++) {
            results[i] = number * (i + 1);
        }

        // Display multiplication table
        System.out.println("\nMultiplication Table of " + number + ":");

        for (int i = 0; i < results.length; i++) {
            System.out.println(number + " x " + (i + 1) + " = " + results[i]);
        }

        sc.close();
    }
}