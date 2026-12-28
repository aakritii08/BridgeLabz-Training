package com.capgemini.training.array.level1practiceprograms;

/**
 * Generates FizzBuzz results from zero to a given number
 * and stores the results in a string array.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class FizzBuzzArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input the upper limit
        System.out.print("Enter a number: ");

        if (!sc.hasNextInt()) {
            System.err.println("Invalid input! Please enter a valid integer.");
            System.exit(1);
        }

        int number = sc.nextInt();

        if (number < 0) {
            System.err.println("Invalid input! Please enter a non-negative number.");
            System.exit(1);
        }

        // Create an array to store FizzBuzz results
        String[] results = new String[number + 1];

        // Generate and store FizzBuzz results
        for (int i = 0; i < results.length; i++) {

            if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        // Display results with their positions
        System.out.println("\nFizzBuzz Results:");

        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + i + ": " + results[i]);
        }

        sc.close();
    }
}