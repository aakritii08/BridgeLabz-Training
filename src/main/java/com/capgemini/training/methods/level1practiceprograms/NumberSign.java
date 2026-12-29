package com.capgemini.training.methods.level1practiceprograms;

/**
 * Checks whether a number is positive, negative, or zero.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class NumberSign {

    // Method to check the sign of a number
    public static int checkNumber(int number) {

        if (number < 0) {
            return -1;
        } else if (number > 0) {
            return 1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int result = checkNumber(number);

        if (result == 1) {
            System.out.println(number + " is a positive number.");
        } else if (result == -1) {
            System.out.println(number + " is a negative number.");
        } else {
            System.out.println("The number is zero.");
        }

        sc.close();
    }
}