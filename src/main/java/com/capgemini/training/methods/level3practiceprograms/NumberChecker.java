
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Checks duck and Armstrong numbers and finds the largest,
 * second largest, smallest, and second smallest digits.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Arrays;
import java.util.Scanner;

public class NumberChecker {

    public static int countDigits(int number) {

        int count = 0;

        do {
            count++;
            number = number / 10;
        } while (number != 0);

        return count;
    }

    public static int[] getDigits(int number) {

        int count = countDigits(number);
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number = number / 10;
        }

        return digits;
    }

    public static boolean isDuckNumber(int[] digits) {

        for (int digit : digits) {
            if (digit != 0) {
                return true;
            }
        }

        return false;
    }

    public static boolean isArmstrongNumber(int[] digits) {

        int sum = 0;
        int power = digits.length;

        for (int digit : digits) {
            sum += (int) Math.pow(digit, power);
        }

        int number = 0;

        for (int digit : digits) {
            number = number * 10 + digit;
        }

        return sum == number;
    }

    public static int[] findLargestAndSecondLargest(int[] digits) {

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int digit : digits) {

            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit > secondLargest && digit < largest) {
                secondLargest = digit;
            }
        }

        return new int[]{largest, secondLargest};
    }

    public static int[] findSmallestAndSecondSmallest(int[] digits) {

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int digit : digits) {

            if (digit < smallest) {
                secondSmallest = smallest;
                smallest = digit;
            } else if (digit < secondSmallest && digit > smallest) {
                secondSmallest = digit;
            }
        }

        return new int[]{smallest, secondSmallest};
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
        System.out.println("Digits array: " + Arrays.toString(digits));

        System.out.println("Duck Number: " + isDuckNumber(digits));
        System.out.println("Armstrong Number: " + isArmstrongNumber(digits));

        int[] largestValues = findLargestAndSecondLargest(digits);

        System.out.println("Largest digit: " + largestValues[0]);

        if (largestValues[1] == Integer.MIN_VALUE) {
            System.out.println("Second largest distinct digit: Not available");
        } else {
            System.out.println("Second largest distinct digit: " + largestValues[1]);
        }

        int[] smallestValues = findSmallestAndSecondSmallest(digits);

        System.out.println("Smallest digit: " + smallestValues[0]);

        if (smallestValues[1] == Integer.MAX_VALUE) {
            System.out.println("Second smallest distinct digit: Not available");
        } else {
            System.out.println("Second smallest distinct digit: " + smallestValues[1]);
        }

        sc.close();
    }
}
