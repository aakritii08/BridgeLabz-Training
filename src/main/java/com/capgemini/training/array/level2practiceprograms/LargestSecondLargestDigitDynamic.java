package com.capgemini.training.array.level2practiceprograms;

/**
 * Extracts all digits from a number using a dynamically expanded array
 * and finds the largest and second largest distinct digits.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class LargestSecondLargestDigitDynamic {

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

        // Extract digits and expand the array when full
        while (number != 0) {

            if (index == maxDigit) {

                maxDigit = maxDigit + 10;

                int[] temp = new int[maxDigit];

                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }

                digits = temp;
            }

            int digit = (int) (number % 10);

            digits[index] = digit;
            index++;

            number = number / 10;
        }

        // Initialize largest and second largest digits
        int largest = 0;
        int secondLargest = 0;

        // Find largest and second largest distinct digits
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