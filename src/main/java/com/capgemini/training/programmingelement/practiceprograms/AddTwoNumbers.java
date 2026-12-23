
package com.capgemini.training.programmingelement.practiceprograms;

import java.util.Scanner;

/**
 * Accepts two numbers from the user and calculates their sum.
 *
 * @author Aakriti
 * @since 20-12-2026
 */
public class AddTwoNumbers {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int firstNumber = scanner.nextInt();

        System.out.print("Enter second number: ");
        int secondNumber = scanner.nextInt();

        int sum = firstNumber + secondNumber;

        System.out.println("Sum: " + sum);

        scanner.close();
    }
}
