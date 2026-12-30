
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Calculates the Euclidean distance between two points
 * and finds the equation of the line passing through them.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class PointsAndLine {

    public static double findDistance(
            double x1, double y1, double x2, double y2) {

        return Math.sqrt(
                Math.pow(x2 - x1, 2) +
                        Math.pow(y2 - y1, 2)
        );
    }

    public static double[] findLineEquation(
            double x1, double y1, double x2, double y2) {

        if (x1 == x2) {
            return null;
        }

        double slope = (y2 - y1) / (x2 - x1);

        double intercept = y1 - slope * x1;

        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();

        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();

        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        double distance = findDistance(x1, y1, x2, y2);

        System.out.println("\nEuclidean Distance: " + distance);

        double[] equation = findLineEquation(x1, y1, x2, y2);

        if (equation == null) {
            System.out.println("Equation of Line: x = " + x1);
        } else {
            double slope = equation[0];
            double intercept = equation[1];

            System.out.println("Slope: " + slope);
            System.out.println("Y-intercept: " + intercept);

            System.out.println("Equation of Line: y = "
                    + slope + "x + " + intercept);
        }

        sc.close();
    }
}
