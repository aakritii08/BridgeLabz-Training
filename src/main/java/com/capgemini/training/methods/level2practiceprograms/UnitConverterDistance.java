package com.capgemini.training.methods.level2practiceprograms;

/**
 * Converts distances between kilometers, miles, meters, and feet.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class UnitConverterDistance {

    // Convert kilometers to miles
    public static double convertKmToMiles(double km) {
        double km2miles = 0.621371;
        return km * km2miles;
    }

    // Convert miles to kilometers
    public static double convertMilesToKm(double miles) {
        double miles2km = 1.60934;
        return miles * miles2km;
    }

    // Convert meters to feet
    public static double convertMetersToFeet(double meters) {
        double meters2feet = 3.28084;
        return meters * meters2feet;
    }

    // Convert feet to meters
    public static double convertFeetToMeters(double feet) {
        double feet2meters = 0.3048;
        return feet * feet2meters;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double km = sc.nextDouble();

        System.out.print("Enter distance in miles: ");
        double miles = sc.nextDouble();

        System.out.print("Enter distance in meters: ");
        double meters = sc.nextDouble();

        System.out.print("Enter distance in feet: ");
        double feet = sc.nextDouble();

        System.out.println("\nKilometers to Miles: " + convertKmToMiles(km));
        System.out.println("Miles to Kilometers: " + convertMilesToKm(miles));
        System.out.println("Meters to Feet: " + convertMetersToFeet(meters));
        System.out.println("Feet to Meters: " + convertFeetToMeters(feet));

        sc.close();
    }
}