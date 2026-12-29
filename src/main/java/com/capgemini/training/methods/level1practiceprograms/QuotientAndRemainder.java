package com.capgemini.training.methods.level1practiceprograms;

/**
 * Calculates the quotient and remainder of two numbers.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class QuotientAndRemainder {

    // Method to calculate remainder and quotient
    public static int[] findRemainderAndQuotient(int number, int divisor) {

        int remainder = number % divisor;
        int quotient = number / divisor;

        return new int[]{remainder, quotient};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        System.out.print("Enter the divisor: ");
        int divisor = sc.nextInt();

        if (divisor == 0) {
            System.out.println("Divisor cannot be zero.");
            sc.close();
            return;
        }

        int[] result = findRemainderAndQuotient(number, divisor);

        System.out.println("Remainder: " + result[0]);
        System.out.println("Quotient: " + result[1]);

        sc.close();
    }
}