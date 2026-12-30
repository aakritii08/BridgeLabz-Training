package com.capgemini.training.methods.level2practiceprograms;

/**
 * Finds the factors of a number and calculates their sum,
 * product, and sum of squares.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class Factors {

    // Method to find and store factors in an array
    public static int[] findFactors(int number) {

        int count = 0;

        // First loop: Count the factors
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        // Second loop: Store the factors
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    // Method to calculate the sum of factors
    public static int findSum(int[] factors) {

        int sum = 0;

        for (int factor : factors) {
            sum += factor;
        }

        return sum;
    }

    // Method to calculate the product of factors
    public static long findProduct(int[] factors) {

        long product = 1;

        for (int factor : factors) {
            product *= factor;
        }

        return product;
    }

    // Method to calculate the sum of squares of factors
    public static double findSumOfSquares(int[] factors) {

        double sum = 0;

        for (int factor : factors) {
            sum += Math.pow(factor, 2);
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive number.");
            sc.close();
            return;
        }

        int[] factors = findFactors(number);

        System.out.print("Factors: ");
        for (int factor : factors) {
            System.out.print(factor + " ");
        }

        System.out.println("\nSum of factors: " + findSum(factors));
        System.out.println("Product of factors: " + findProduct(factors));
        System.out.println("Sum of squares of factors: " + findSumOfSquares(factors));

        sc.close();
    }
}