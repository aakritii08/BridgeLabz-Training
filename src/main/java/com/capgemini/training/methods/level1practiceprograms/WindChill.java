package com.capgemini.training.methods.level1practiceprograms;

/**
 * Calculates wind chill using temperature and wind speed.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class WindChill {

    // Method to calculate wind chill
    public double calculateWindChill(double temperature, double windSpeed) {

        double windChill = 35.74 + (0.6215 * temperature)
                + ((0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16));

        return windChill;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double temperature = sc.nextDouble();

        System.out.print("Enter wind speed in miles per hour: ");
        double windSpeed = sc.nextDouble();

        if (temperature > 50 || windSpeed < 3 || windSpeed > 120) {
            System.out.println("Please enter valid values. Temperature must be at most 50°F and wind speed must be between 3 and 120 mph.");
            sc.close();
            return;
        }

        WindChill obj = new WindChill();

        double result = obj.calculateWindChill(temperature, windSpeed);

        System.out.printf("Wind chill: %.2f°F%n", result);

        sc.close();
    }
}