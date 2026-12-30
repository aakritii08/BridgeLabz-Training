
package com.capgemini.training.methods.level2practiceprograms;

/**
 * Converts distances between yards, feet, meters, inches, and centimeters.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class UnitConverterYardsAndInches {

    public static double convertYardsToFeet(double yards) {
        return yards * 3;
    }

    public static double convertFeetToYards(double feet) {
        return feet * 0.333333;
    }

    public static double convertMetersToInches(double meters) {
        return meters * 39.3701;
    }

    public static double convertInchesToMeters(double inches) {
        return inches * 0.0254;
    }

    public static double convertInchesToCentimeters(double inches) {
        return inches * 2.54;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in yards: ");
        double yards = sc.nextDouble();

        System.out.print("Enter distance in feet: ");
        double feet = sc.nextDouble();

        System.out.print("Enter distance in meters: ");
        double meters = sc.nextDouble();

        System.out.print("Enter distance in inches: ");
        double inches = sc.nextDouble();

        System.out.println("\nYards to Feet: " + convertYardsToFeet(yards));
        System.out.println("Feet to Yards: " + convertFeetToYards(feet));
        System.out.println("Meters to Inches: " + convertMetersToInches(meters));
        System.out.println("Inches to Meters: " + convertInchesToMeters(inches));
        System.out.println("Inches to Centimeters: " + convertInchesToCentimeters(inches));

        sc.close();
    }
}
