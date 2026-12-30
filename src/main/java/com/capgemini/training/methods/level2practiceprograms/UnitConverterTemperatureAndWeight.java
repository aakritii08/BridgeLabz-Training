
package com.capgemini.training.methods.level2practiceprograms;

/**
 * Converts temperature, weight, and volume between different units.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class UnitConverterTemperatureAndWeight {

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    public static double convertPoundsToKilograms(double pounds) {
        return pounds * 0.453592;
    }

    public static double convertKilogramsToPounds(double kilograms) {
        return kilograms * 2.20462;
    }

    public static double convertGallonsToLiters(double gallons) {
        return gallons * 3.78541;
    }

    public static double convertLitersToGallons(double liters) {
        return liters * 0.264172;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();

        System.out.print("Enter weight in pounds: ");
        double pounds = sc.nextDouble();

        System.out.print("Enter weight in kilograms: ");
        double kilograms = sc.nextDouble();

        System.out.print("Enter volume in gallons: ");
        double gallons = sc.nextDouble();

        System.out.print("Enter volume in liters: ");
        double liters = sc.nextDouble();

        System.out.println("\nFahrenheit to Celsius: "
                + convertFahrenheitToCelsius(fahrenheit));

        System.out.println("Celsius to Fahrenheit: "
                + convertCelsiusToFahrenheit(celsius));

        System.out.println("Pounds to Kilograms: "
                + convertPoundsToKilograms(pounds));

        System.out.println("Kilograms to Pounds: "
                + convertKilogramsToPounds(kilograms));

        System.out.println("Gallons to Liters: "
                + convertGallonsToLiters(gallons));

        System.out.println("Liters to Gallons: "
                + convertLitersToGallons(liters));

        sc.close();
    }
}
