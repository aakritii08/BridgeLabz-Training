
package com.capgemini.training.methods.level2practiceprograms;

/**
 * Calculates BMI and determines the weight status of 10 people.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class BMIOfTeam {

    public static void calculateBMI(double[][] team) {

        for (int i = 0; i < team.length; i++) {

            double weight = team[i][0];
            double heightInMeters = team[i][1] / 100.0;

            team[i][2] = weight / (heightInMeters * heightInMeters);
        }
    }

    public static String[] findBMIStatus(double[][] team) {

        String[] status = new String[team.length];

        for (int i = 0; i < team.length; i++) {

            double bmi = team[i][2];

            if (bmi < 18.5) {
                status[i] = "Underweight";
            } else if (bmi < 25) {
                status[i] = "Normal";
            } else if (bmi < 30) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        return status;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Column 0 = Weight in kg
        // Column 1 = Height in cm
        // Column 2 = BMI
        double[][] team = new double[10][3];

        for (int i = 0; i < team.length; i++) {

            System.out.println("\nPerson " + (i + 1));

            do {
                System.out.print("Enter weight in kg: ");
                team[i][0] = sc.nextDouble();

                if (team[i][0] <= 0) {
                    System.out.println("Weight must be greater than zero.");
                }

            } while (team[i][0] <= 0);

            do {
                System.out.print("Enter height in cm: ");
                team[i][1] = sc.nextDouble();

                if (team[i][1] <= 0) {
                    System.out.println("Height must be greater than zero.");
                }

            } while (team[i][1] <= 0);
        }

        calculateBMI(team);

        String[] status = findBMIStatus(team);

        System.out.println("\nBMI Report:");

        for (int i = 0; i < team.length; i++) {

            System.out.printf(
                    "Person %d - Weight: %.2f kg, Height: %.2f cm, BMI: %.2f, Status: %s%n",
                    (i + 1), team[i][0], team[i][1], team[i][2], status[i]
            );
        }

        sc.close();
    }
}
