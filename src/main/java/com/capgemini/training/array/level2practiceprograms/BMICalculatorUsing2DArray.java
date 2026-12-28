package com.capgemini.training.array.level2practiceprograms;

/**
 * Calculates BMI using a two-dimensional array and determines weight status.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class BMICalculatorUsing2DArray {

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

        // Columns: 0 = Weight, 1 = Height, 2 = BMI
        double[][] personData = new double[number][3];

        // Store status separately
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

            personData[i][0] = sc.nextDouble();

            if (personData[i][0] <= 0) {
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

            personData[i][1] = sc.nextDouble();

            if (personData[i][1] <= 0) {
                System.out.println("Height must be greater than zero.");
                sc.close();
                return;
            }

            // Calculate BMI
            personData[i][2] = personData[i][0] /
                    (personData[i][1] * personData[i][1]);

            // Determine BMI status
            if (personData[i][2] <= 18.4) {
                status[i] = "Underweight";
            } else if (personData[i][2] <= 24.9) {
                status[i] = "Normal";
            } else if (personData[i][2] <= 39.9) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        // Display BMI details
        System.out.println("\nBMI Details");

        for (int i = 0; i < number; i++) {

            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + personData[i][0] + " kg");
            System.out.println("Height: " + personData[i][1] + " m");
            System.out.printf("BMI: %.2f%n", personData[i][2]);
            System.out.println("Status: " + status[i]);
        }

        sc.close();
    }
}