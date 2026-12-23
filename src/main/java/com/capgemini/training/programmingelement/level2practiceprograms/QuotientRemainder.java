package com.capgemini.training.programmingelement.level2practiceprograms;

import java.util.Scanner;

/**
 * Calculates the quotient and remainder of two numbers.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class QuotientRemainder {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        int quotient = number1 / number2;
        int remainder = number1 % number2;

        System.out.println("The Quotient is " + quotient
                + " and Remainder is " + remainder
                + " of two numbers " + number1 + " and " + number2);

        input.close();
    }
}