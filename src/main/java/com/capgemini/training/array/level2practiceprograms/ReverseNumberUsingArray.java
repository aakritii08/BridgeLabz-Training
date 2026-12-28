package com.capgemini.training.array.level2practiceprograms;

/**
 * Reverses a number by storing its digits in an array.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class ReverseNumberUsingArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");

        if (!sc.hasNextLong()) {
            System.err.println("Invalid input! Please enter a valid whole number.");
            sc.close();
            return;
        }

        long number = sc.nextLong();

        if (number <= 0) {
            System.err.println("Number must be greater than zero.");
            sc.close();
            return;
        }

        // Count the number of digits
        long temp = number;
        int count = 0;

        while (temp != 0) {
            count++;
            temp = temp / 10;
        }

        // Store digits in an array
        int[] digits = new int[count];

        temp = number;

        for (int i = 0; i < count; i++) {
            digits[i] = (int) (temp % 10);
            temp = temp / 10;
        }

        // Create another array to store reversed digits
        int[] reversedDigits = new int[count];

        for (int i = 0; i < count; i++) {
            reversedDigits[i] = digits[count - 1 - i];
        }

        // Display digits in reverse order
        System.out.print("Reversed number: ");

        for (int i = 0; i < count; i++) {
            System.out.print(digits[i]);
        }

        System.out.println();

        sc.close();
    }
}