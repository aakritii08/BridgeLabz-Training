package com.capgemini.training.array.level1practiceprograms;

/**
 * Separates odd and even numbers between 1 and a given
 * natural number into two different arrays.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class OddEvenArrays {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input the upper limit
        System.out.print("Enter a natural number: ");

        if (!sc.hasNextInt()) {
            System.err.println("Invalid input! Please enter a valid integer.");
            System.exit(1);
        }

        int number = sc.nextInt();

        if (number <= 0) {
            System.err.println("Invalid input! Please enter a natural number greater than zero.");
            System.exit(1);
        }

        // Calculate array sizes
        int oddCount = (number + 1) / 2;
        int evenCount = number / 2;

        int[] oddNumbers = new int[oddCount];
        int[] evenNumbers = new int[evenCount];

        int oddIndex = 0;
        int evenIndex = 0;

        // Separate odd and even numbers
        for (int i = 1; i <= number; i++) {

            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        // Display odd numbers
        System.out.println("\nOdd Numbers:");

        for (int i = 0; i < oddNumbers.length; i++) {
            System.out.print(oddNumbers[i] + " ");
        }

        // Display even numbers
        System.out.println("\n\nEven Numbers:");

        for (int i = 0; i < evenNumbers.length; i++) {
            System.out.print(evenNumbers[i] + " ");
        }

        sc.close();
    }
}