
package com.capgemini.training.controlflow.level3practiceprograms;

import java.util.Scanner;

/**
 * Performs basic arithmetic operations using switch-case.
 *
 * @author Aakriti
 * @since 24-12-2026
 */
public class CalculatorSwitchCase {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read two numbers
        System.out.print("Enter first number: ");
        double first = input.nextDouble();

        System.out.print("Enter second number: ");
        double second = input.nextDouble();

        // Read the arithmetic operator
        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Perform the selected arithmetic operation
        switch (op) {
            case "+":
                System.out.println("Result: " + (first + second));
                break;

            case "-":
                System.out.println("Result: " + (first - second));
                break;

            case "*":
                System.out.println("Result: " + (first * second));
                break;

            case "/":
                if (second != 0) {
                    System.out.println("Result: " + (first / second));
                } else {
                    System.out.println("Division by zero is not allowed.");
                }
                break;

            default:
                System.out.println("Invalid Operator");
        }

        input.close();
    }
}
