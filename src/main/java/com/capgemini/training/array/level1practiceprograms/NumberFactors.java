package com.capgemini.training.array.level1practiceprograms;

/**
 * Finds all factors of a number and stores them in a dynamically
 * expanded array when the initial capacity becomes full.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;
import java.util.Arrays;

public class NumberFactors {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int maxFactor = 10;

        // Input a number
        System.out.print("Enter a positive integer: ");

        if (!sc.hasNextInt()) {
            System.err.println("Invalid input! Please enter an integer.");
            System.exit(1);
        }

        int number = sc.nextInt();

        if (number <= 0) {
            System.err.println("Invalid input! Number must be greater than zero.");
            System.exit(1);
        }

        int[] factors = new int[maxFactor];
        int count = 0;

        // Find factors and expand the array when full
        for (int i = 1; i <= number; i++) {

            if (number % i == 0) {

                if (count == factors.length) {
                    factors = Arrays.copyOf(factors, factors.length + maxFactor);
                }

                factors[count] = i;
                count++;
            }
        }

        // Display factors
        System.out.println("\nFactors of " + number + ":");

        for (int i = 0; i < count; i++) {
            System.out.print(factors[i] + " ");
        }

        System.out.println();

        sc.close();
    }
}