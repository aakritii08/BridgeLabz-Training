package com.capgemini.training.array.level2practiceprograms;

/**
 * Counts the frequency of each digit in a given number using arrays.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class DigitFrequency {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");

        if (!sc.hasNextLong()) {
            System.out.println("Invalid input! Enter a valid whole number.");
            sc.close();
            return;
        }

        long number = sc.nextLong();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
            sc.close();
            return;
        }

        // Create an array to store the digits
        String numberText = Long.toString(number);
        int[] digits = new int[numberText.length()];

        // Create a frequency array for digits 0 to 9
        int[] frequency = new int[10];

        // Extract digits and count their frequency
        for (int i = 0; i < numberText.length(); i++) {

            digits[i] = numberText.charAt(i) - '0';

            frequency[digits[i]]++;
        }

        // Display digit frequencies
        System.out.println("\nDigit Frequencies");

        for (int i = 0; i < frequency.length; i++) {

            if (frequency[i] > 0) {
                System.out.println(i + " occurs " + frequency[i] + " time(s)");
            }
        }

        sc.close();
    }
}