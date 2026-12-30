
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Reverses the digits of a number, compares digit arrays,
 * and checks palindrome and duck numbers.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Arrays;
import java.util.Scanner;

public class NumberCheckerPalindrome {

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

    public static int[] reverseDigits(int[] digits) {

        int[] reversed = new int[digits.length];

        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }

        return reversed;
    }

    public static boolean compareArrays(int[] array1, int[] array2) {

        if (array1.length != array2.length) {
            return false;
        }

        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                return false;
            }
        }

        return true;
    }

    public static boolean isPalindrome(int[] digits) {

        int[] reversed = reverseDigits(digits);

        return compareArrays(digits, reversed);
    }

    public static boolean isDuckNumber(int[] digits) {

        for (int digit : digits) {
            if (digit != 0) {
                return true;
            }
        }

        return false;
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

        int[] digits = getDigits(number);
        int[] reversed = reverseDigits(digits);

        System.out.println("\nOriginal digits: " + Arrays.toString(digits));
        System.out.println("Reversed digits: " + Arrays.toString(reversed));

        System.out.println("Arrays are equal: "
                + compareArrays(digits, reversed));

        System.out.println("Palindrome Number: "
                + isPalindrome(digits));

        System.out.println("Duck Number: "
                + isDuckNumber(digits));

        sc.close();
    }
}
