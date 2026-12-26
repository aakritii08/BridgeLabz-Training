
package com.capgemini.training.controlflow.level3practiceprograms;

import java.util.Scanner;

/**
 * Calculates Body Mass Index (BMI) and determines the weight status.
 *
 * @author Aakriti
 * @since 24-12-2026
 */
public class BMICalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read weight and height from the user
        System.out.print("Enter weight in kilograms: ");
        double weight = input.nextDouble();

        System.out.print("Enter height in centimetres: ");
        double height = input.nextDouble();

        // Convert height from centimetres to metres
        double heightInMetres = height / 100;

        // Validate input values
        if (weight <= 0 || height <= 0) {
            System.out.println("Weight and height must be greater than zero.");
        } else {

            // Calculate BMI
            double bmi = weight / (heightInMetres * heightInMetres);

            String status;

            // Determine BMI status
            if (bmi <= 18.4) {
                status = "Underweight";
            } else if (bmi <= 24.9) {
                status = "Normal";
            } else if (bmi <= 39.9) {
                status = "Overweight";
            } else {
                status = "Obese";
            }

            // Display BMI and status
            System.out.printf("BMI: %.2f%n", bmi);
            System.out.println("Status: " + status);
        }

        input.close();
    }
}
