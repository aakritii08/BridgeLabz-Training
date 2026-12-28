package com.capgemini.training.array.level1practiceprograms;

/**
 * Classifies five numbers as positive, negative, or zero.
 * Also checks whether positive numbers are even or odd
 * and compares the first and last array elements.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class NumberClassification {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalNumbers = 5;
        int[] numbers = new int[totalNumbers];

        // Input five numbers
        for (int i = 0; i < numbers.length; i++) {

            System.out.print("Enter number " + (i + 1) + ": ");

            if (!sc.hasNextInt()) {
                System.err.println("Invalid input! Please enter an integer.");
                System.exit(1);
            }

            numbers[i] = sc.nextInt();
        }

        // Classify numbers
        System.out.println("\nNumber Classification:");

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > 0) {

                System.out.print(numbers[i] + " is positive and ");

                if (numbers[i] % 2 == 0) {
                    System.out.println("even.");
                } else {
                    System.out.println("odd.");
                }

            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative.");
            } else {
                System.out.println(numbers[i] + " is zero.");
            }
        }

        // Compare first and last elements
        System.out.println("\nComparing first and last elements:");

        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println("First and last elements are equal.");
        } else if (numbers[0] > numbers[numbers.length - 1]) {
            System.out.println("First element is greater than the last element.");
        } else {
            System.out.println("First element is less than the last element.");
        }

        sc.close();
    }
}