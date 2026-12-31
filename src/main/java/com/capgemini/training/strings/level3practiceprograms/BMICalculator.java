
package com.capgemini.training.strings.level3practiceprograms;

/**
 * Program to calculate BMI and determine the health
 * status of 10 people using 2D arrays.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class BMICalculator {

    // Calculate BMI and determine status for one person
    public static String[] calculateBMIStatus(double weight, double height) {

        double heightInMeters = height / 100.0;

        double bmi = weight / (heightInMeters * heightInMeters);

        String status;

        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25) {
            status = "Normal";
        } else if (bmi < 30) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        return new String[]{
                String.format("%.2f", bmi),
                status
        };
    }

    // Calculate BMI and status for all people
    public static String[][] calculateAllBMI(String[][] people) {

        String[][] result = new String[people.length][4];

        for (int i = 0; i < people.length; i++) {

            double weight = Double.parseDouble(people[i][0]);
            double height = Double.parseDouble(people[i][1]);

            String[] bmiData = calculateBMIStatus(weight, height);

            result[i][0] = people[i][1];
            result[i][1] = people[i][0];
            result[i][2] = bmiData[0];
            result[i][3] = bmiData[1];
        }

        return result;
    }

    // Display BMI results in tabular format
    public static void displayBMI(String[][] result) {

        System.out.println("\nBMI Report");
        System.out.println("------------------------------------------------");
        System.out.printf("%-10s %-12s %-10s %-15s%n",
                "Person", "Height(cm)", "Weight(kg)", "BMI Status");

        System.out.println("------------------------------------------------");

        for (int i = 0; i < result.length; i++) {

            System.out.printf("%-10d %-12s %-10s %-15s%n",
                    i + 1,
                    result[i][0],
                    result[i][1],
                    result[i][3] + " (" + result[i][2] + ")");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numberOfPeople = 10;

        // First column stores weight, second column stores height
        String[][] people = new String[numberOfPeople][2];

        for (int i = 0; i < numberOfPeople; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight (kg): ");
            people[i][0] = sc.nextLine();

            System.out.print("Enter height (cm): ");
            people[i][1] = sc.nextLine();
        }

        String[][] result = calculateAllBMI(people);

        displayBMI(result);

        sc.close();
    }
}
