
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Calculates the sum and sum of squares of digits,
 * checks Harshad numbers, and finds digit frequencies.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Arrays;
import java.util.Scanner;

public class NumberCheckerHarshad {

    public static int countDigits(int number) {

        int count = 0;

        do {
            count++;
            number /= 10;
        } while (number != 0);

        return count;
    }

    public static int[] getDigits(int number) {

        int count = countDigits(number);
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }

        return digits;
    }

    public static int findSumOfDigits(int[] digits) {

        int sum = 0;

        for (int digit : digits) {
            sum += digit;
        }

        return sum;
    }

    public static double findSumOfSquares(int[] digits) {

        double sum = 0;

        for (int digit : digits) {
            sum += Math.pow(digit, 2);
        }

        return sum;
    }

    public static boolean isHarshadNumber(int number, int[] digits) {

        int sum = findSumOfDigits(digits);

        return number % sum == 0;
    }

    public static int[][] findDigitFrequency(int[] digits) {

        int[][] frequency = new int[10][2];

        for (int i = 0; i < 10; i++) {
            frequency[i][0] = i;
            frequency[i][1] = 0;
        }

        for (int digit : digits) {
            frequency[digit][1]++;
        }

        return frequency;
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

        int count = countDigits(number);
        int[] digits = getDigits(number);

        System.out.println("\nNumber of digits: " + count);
        System.out.println("Digits: " + Arrays.toString(digits));

        System.out.println("Sum of digits: " + findSumOfDigits(digits));

        System.out.println("Sum of squares of digits: "
                + findSumOfSquares(digits));

        System.out.println("Harshad Number: "
                + isHarshadNumber(number, digits));

        int[][] frequency = findDigitFrequency(digits);

        System.out.println("\nDigit Frequency:");

        System.out.println("Digit\tFrequency");

        for (int i = 0; i < frequency.length; i++) {

            if (frequency[i][1] > 0) {
                System.out.println(
                        frequency[i][0] + "\t" + frequency[i][1]
                );
            }
        }

        sc.close();
    }
}
