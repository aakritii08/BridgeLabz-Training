package com.capgemini.training.methods.level1practiceprograms;

/**
 * Calculates sine, cosine, and tangent of an angle.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class TrigonometricFunctions {

    // Method to calculate trigonometric functions
    public double[] calculateTrigonometricFunctions(double angle) {

        double radians = Math.toRadians(angle);

        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);

        return new double[]{sine, cosine, tangent};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter angle in degrees: ");
        double angle = sc.nextDouble();

        TrigonometricFunctions obj = new TrigonometricFunctions();

        double[] result = obj.calculateTrigonometricFunctions(angle);

        System.out.printf("Sine: %.4f%n", result[0]);
        System.out.printf("Cosine: %.4f%n", result[1]);

        if (Math.abs(Math.cos(Math.toRadians(angle))) < 1e-10) {
            System.out.println("Tangent: Undefined");
        } else {
            System.out.printf("Tangent: %.4f%n", result[2]);
        }

        sc.close();
    }
}