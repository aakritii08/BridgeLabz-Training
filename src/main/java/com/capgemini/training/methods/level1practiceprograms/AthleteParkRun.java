package com.capgemini.training.methods.level1practiceprograms;

/**
 * Calculates the number of rounds an athlete must run around a triangular park
 * to complete 5 km.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class AthleteParkRun {

    // Method to calculate the perimeter of the triangular park
    public static double calculatePerimeter(double side1, double side2, double side3) {

        return side1 + side2 + side3;
    }

    // Method to calculate the number of rounds required
    public static int calculateRounds(double perimeter) {

        double distanceToRun = 5000; // 5 km in metres

        return (int) Math.ceil(distanceToRun / perimeter);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of side 1 in metres: ");
        double side1 = sc.nextDouble();

        System.out.print("Enter the length of side 2 in metres: ");
        double side2 = sc.nextDouble();

        System.out.print("Enter the length of side 3 in metres: ");
        double side3 = sc.nextDouble();

        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            System.out.println("Side lengths must be positive.");
            sc.close();
            return;
        }

        double perimeter = calculatePerimeter(side1, side2, side3);
        int rounds = calculateRounds(perimeter);

        System.out.println("Perimeter of the park: " + perimeter + " metres");
        System.out.println("Number of rounds required: " + rounds);

        sc.close();
    }
}