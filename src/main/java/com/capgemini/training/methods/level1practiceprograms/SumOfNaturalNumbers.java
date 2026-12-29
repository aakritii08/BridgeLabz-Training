package com.capgemini.training.methods.level1practiceprograms;

/**
 * Calculates the sum of the first n natural numbers.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class SumOfNaturalNumbers {

    // Method to calculate the sum using a loop
    public static int calculateSum(int n) {

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Please enter a positive natural number.");
            sc.close();
            return;
        }

        int result = calculateSum(n);

        System.out.println("Sum of the first " + n + " natural numbers: " + result);

        sc.close();
    }
}