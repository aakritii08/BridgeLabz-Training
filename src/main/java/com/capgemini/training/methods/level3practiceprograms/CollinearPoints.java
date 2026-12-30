
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Checks whether three points are collinear using
 * slope comparison and the area of a triangle.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class CollinearPoints {

    public static boolean areCollinearUsingSlope(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {

        double slopeAB = (y2 - y1) / (x2 - x1);
        double slopeBC = (y3 - y2) / (x3 - x2);

        if (Double.isInfinite(slopeAB) && Double.isInfinite(slopeBC)) {
            return true;
        }

        if (Double.isInfinite(slopeAB) || Double.isInfinite(slopeBC)) {
            return false;
        }

        return Math.abs(slopeAB - slopeBC) < 1e-9;
    }

    public static boolean areCollinearUsingArea(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {

        double area = 0.5 * Math.abs(
                x1 * (y2 - y3) +
                        x2 * (y3 - y1) +
                        x3 * (y1 - y2)
        );

        return area < 1e-9;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter coordinates of three points:");

        System.out.print("Enter x1 and y1: ");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        System.out.print("Enter x2 and y2: ");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        System.out.print("Enter x3 and y3: ");
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();

        boolean slopeResult = areCollinearUsingSlope(
                x1, y1, x2, y2, x3, y3);

        boolean areaResult = areCollinearUsingArea(
                x1, y1, x2, y2, x3, y3);

        System.out.println("\nUsing Slope Method: " + slopeResult);
        System.out.println("Using Area Method: " + areaResult);

        sc.close();
    }
}
