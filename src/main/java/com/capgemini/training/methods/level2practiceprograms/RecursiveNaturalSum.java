package com.capgemini.training.methods.level2practiceprograms;

/**
 * Calculates the sum of natural numbers using recursion
 * and compares it with the mathematical formula.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class RecursiveNaturalSum {

    // Method to calculate sum using recursion
    public static int calculateSumUsingRecursion(int n) {

        if (n == 1) {
            return 1;
        }

        return n + calculateSumUsingRecursion(n - 1);
    }

    // Method to calculate sum using formula
    public static int calculateSumUsingFormula(int n) {

        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Please enter a natural number.");
            sc.close();
            return;
        }

        int recursiveSum = calculateSumUsingRecursion(n);
        int formulaSum = calculateSumUsingFormula(n);

        System.out.println("Sum using recursion: " + recursiveSum);
        System.out.println("Sum using formula: " + formulaSum);

        if (recursiveSum == formulaSum) {
            System.out.println("Both results are equal. Calculation is correct.");
        } else {
            System.out.println("Results do not match.");
        }

        sc.close();
    }
}