package com.capgemini.training.programmingelement.level2practiceprograms;

import java.util.Scanner;

/**
 * Calculates the number of rounds needed to complete a 5 km run.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class AthleteRounds {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first side of triangle (meters): ");
        double side1 = input.nextDouble();

        System.out.print("Enter second side of triangle (meters): ");
        double side2 = input.nextDouble();

        System.out.print("Enter third side of triangle (meters): ");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double totalDistance = 5000;

        double rounds = totalDistance / perimeter;

        System.out.println("The total number of rounds the athlete will run is "
                + rounds + " to complete 5 km");

        input.close();
    }
}