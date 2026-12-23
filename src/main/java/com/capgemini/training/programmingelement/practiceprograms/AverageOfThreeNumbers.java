
package com.capgemini.training.programmingelement.practiceprograms;

import java.util.Scanner;

/**
 * Calculates the average of three numbers.
 *
 * @author Aakriti
 * @since 21-12-2026
 */
public class AverageOfThreeNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.print("Enter third number: ");
        double num3 = sc.nextDouble();

        double average = (num1 + num2 + num3) / 3;

        System.out.println("Average: " + average);

        sc.close();
    }
}
