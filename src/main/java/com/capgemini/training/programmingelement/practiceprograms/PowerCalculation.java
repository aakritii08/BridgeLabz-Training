
package com.capgemini.training.programmingelement.practiceprograms;

import java.util.Scanner;

/**
 * Calculates the power of a number.
 *
 * @author Aakriti
 * @since 21-12-2026
 */
public class PowerCalculation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base: ");
        double base = sc.nextDouble();

        System.out.print("Enter exponent: ");
        double exponent = sc.nextDouble();

        double result = Math.pow(base, exponent);

        System.out.println("Result: " + result);

        sc.close();
    }
}
