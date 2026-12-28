package com.capgemini.training.array.level1practiceprograms;

/**
 * Stores up to 10 positive numbers in an array and calculates their sum.
 * Input stops when the user enters zero or a negative number.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class PositiveNumbersSum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int maxNumbers = 10;
        double[] numbers = new double[maxNumbers];

        int count = 0;
        double sum = 0;

        // Accept positive numbers
        while (count < numbers.length) {

            System.out.print("Enter a positive number (0 or negative to stop): ");

            if (!sc.hasNextDouble()) {
                System.err.println("Invalid input! Please enter a valid number.");
                System.exit(1);
            }

            double number = sc.nextDouble();

            if (number <= 0) {
                break;
            }

            numbers[count] = number;
            sum = sum + number;
            count++;
        }

        // Display stored numbers
        System.out.println("\nStored positive numbers:");

        for (int i = 0; i < count; i++) {
            System.out.println(numbers[i]);
        }

        // Display sum
        System.out.println("Sum of positive numbers: " + sum);

        sc.close();
    }
}