package com.capgemini.training.array.level2practiceprograms;

/**
 * Extracts digits from a number and finds the largest
 * and second largest digits using an array.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class LargestSecondLargestDigit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int maxDigit = 10;
        int[] digits = new int[maxDigit];

        int index = 0;

        // Input a number
        System.out.print("Enter a positive number: ");

        if (!sc.hasNextLong()) {
            System.err.println("Invalid input! Please enter a valid whole number.");
            System.exit(1);
        }

        long number = sc.nextLong();

        if (number <= 0) {
            System.err.println("Invalid input! Number must be greater than zero.");
            System.exit(1);
        }

        // Extract digits and store them in the array
        while (number != 0 && index < maxDigit) {

            int digit = (int) (number % 10);

            digits[index] = digit;
            index++;

            number = number / 10;
        }

        // Initialize largest and second largest digits
        int largest = 0;
        int secondLargest = 0;

        // Find largest and second largest digits
        for (int i = 0; i < index; i++) {

            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        // Display results
        System.out.println("\nLargest digit: " + largest);

        if (largest == secondLargest || index < 2) {
            System.out.println("Second largest distinct digit does not exist.");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }

        sc.close();
    }
}