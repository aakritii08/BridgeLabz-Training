package com.capgemini.training.array.level2practiceprograms;

/**
 * Calculates BMI for multiple people and determines their weight status.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class BMICalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of people: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input!");
            sc.close();
            return;
        }

        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Number of people must be greater than zero.");
            sc.close();
            return;
        }

        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmi = new double[number];
        String[] status = new String[number];

        // Input weight and height
        for (int i = 0; i < number; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kg: ");

            if (!sc.hasNextDouble()) {
                System.out.println("Invalid weight input.");
                sc.close();
                return;
            }

            weight[i] = sc.nextDouble();

            if (weight[i] <= 0) {
                System.out.println("Weight must be greater than zero.");
                sc.close();
                return;
            }

            System.out.print("Enter height in metres: ");

            if (!sc.hasNextDouble()) {
                System.out.println("Invalid height input.");
                sc.close();
                return;
            }

            height[i] = sc.nextDouble();

            if (height[i] <= 0) {
                System.out.println("Height must be greater than zero.");
                sc.close();
                return;
            }

            // Calculate BMI
            bmi[i] = weight[i] / (height[i] * height[i]);

            // Determine BMI status
            if (bmi[i] <= 18.4) {
                status[i] = "Underweight";
            } else if (bmi[i] <= 24.9) {
                status[i] = "Normal";
            } else if (bmi[i] <= 39.9) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        // Display BMI details
        System.out.println("\nBMI Details");

        for (int i = 0; i < number; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + weight[i] + " kg");
            System.out.println("Height: " + height[i] + " m");
            System.out.printf("BMI: %.2f%n", bmi[i]);
            System.out.println("Status: " + status[i]);
        }

        sc.close();
    }
}