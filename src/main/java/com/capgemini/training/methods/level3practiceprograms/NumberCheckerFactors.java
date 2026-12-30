
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Finds factors of a number and checks whether it is
 * perfect, abundant, deficient, or strong.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Arrays;
import java.util.Scanner;

public class NumberCheckerFactors {

    public static int[] findFactors(int number) {

        int count = 0;

        // First loop: count the factors
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        // Second loop: store the factors
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index++] = i;
            }
        }

        return factors;
    }

    public static int findGreatestFactor(int[] factors) {

        int greatest = Integer.MIN_VALUE;

        for (int factor : factors) {
            if (factor > greatest) {
                greatest = factor;
            }
        }

        return greatest;
    }

    public static int findSumOfFactors(int[] factors) {

        int sum = 0;

        for (int factor : factors) {
            sum += factor;
        }

        return sum;
    }

    public static long findProductOfFactors(int[] factors) {

        long product = 1;

        for (int factor : factors) {
            product *= factor;
        }

        return product;
    }

    public static double findProductOfCubes(int[] factors) {

        double product = 1;

        for (int factor : factors) {
            product *= Math.pow(factor, 3);
        }

        return product;
    }

    public static int findSumOfProperDivisors(int[] factors) {

        int sum = 0;

        for (int factor : factors) {
            if (factor != factors[factors.length - 1]) {
                sum += factor;
            }
        }

        return sum;
    }

    public static boolean isPerfectNumber(int number, int[] factors) {

        return findSumOfProperDivisors(factors) == number;
    }

    public static boolean isAbundantNumber(int number, int[] factors) {

        return findSumOfProperDivisors(factors) > number;
    }

    public static boolean isDeficientNumber(int number, int[] factors) {

        return findSumOfProperDivisors(factors) < number;
    }

    public static int factorial(int digit) {

        int fact = 1;

        for (int i = 1; i <= digit; i++) {
            fact *= i;
        }

        return fact;
    }

    public static boolean isStrongNumber(int number) {

        int temp = number;
        int sum = 0;

        while (temp > 0) {

            int digit = temp % 10;

            sum += factorial(digit);

            temp /= 10;
        }

        return sum == number;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
            sc.close();
            return;
        }

        int[] factors = findFactors(number);

        System.out.println("\nFactors: " + Arrays.toString(factors));

        System.out.println("Greatest Factor: " + findGreatestFactor(factors));

        System.out.println("Sum of Factors: " + findSumOfFactors(factors));

        System.out.println("Product of Factors: " + findProductOfFactors(factors));

        System.out.println("Product of Cubes of Factors: "
                + findProductOfCubes(factors));

        System.out.println("Perfect Number: " + isPerfectNumber(number, factors));

        System.out.println("Abundant Number: " + isAbundantNumber(number, factors));

        System.out.println("Deficient Number: " + isDeficientNumber(number, factors));

        System.out.println("Strong Number: " + isStrongNumber(number));

        sc.close();
    }
}
