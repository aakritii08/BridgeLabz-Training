package com.capgemini.training.programmingelement.level2practiceprograms;

import java.util.Scanner;

/**
 * Swaps the values of two numbers using a temporary variable.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class SwapNumbers {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        int temp = number1;
        number1 = number2;
        number2 = temp;

        System.out.println("The swapped numbers are "
                + number1 + " and " + number2);

        input.close();
    }
}