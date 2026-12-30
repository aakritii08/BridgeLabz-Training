
package com.capgemini.training.methods.level2practiceprograms;

/**
 * Checks whether numbers are positive, negative, or zero,
 * identifies even positive numbers, and compares two numbers.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class NumberAnalysis {

    public static boolean isPositive(int number) {
        return number > 0;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static int compare(int number1, int number2) {

        if (number1 > number2) {
            return 1;
        } else if (number1 == number2) {
            return 0;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        System.out.println("\nNumber Analysis:");

        for (int i = 0; i < numbers.length; i++) {

            int number = numbers[i];

            if (isPositive(number)) {

                System.out.println(number + " is positive.");

                if (isEven(number)) {
                    System.out.println(number + " is even.");
                } else {
                    System.out.println(number + " is odd.");
                }

            } else if (number < 0) {
                System.out.println(number + " is negative.");
            } else {
                System.out.println("The number is zero.");
            }
        }

        int result = compare(numbers[0], numbers[4]);

        System.out.println("\nComparison of first and last numbers:");

        if (result == 1) {
            System.out.println("First number is greater.");
        } else if (result == 0) {
            System.out.println("Both numbers are equal.");
        } else {
            System.out.println("First number is smaller.");
        }

        sc.close();
    }
}
