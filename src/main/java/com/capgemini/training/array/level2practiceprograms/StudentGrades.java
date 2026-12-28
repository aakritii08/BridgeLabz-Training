package com.capgemini.training.array.level2practiceprograms;

/**
 * Calculates student percentages and grades using separate arrays.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class StudentGrades {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input!");
            sc.close();
            return;
        }

        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Number of students must be greater than zero.");
            sc.close();
            return;
        }

        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] maths = new double[number];
        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Input marks for each student
        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Physics marks: ");
            physics[i] = sc.nextDouble();

            if (physics[i] < 0 || physics[i] > 100) {
                System.out.println("Invalid marks. Enter marks between 0 and 100.");
                i--;
                continue;
            }

            System.out.print("Enter Chemistry marks: ");
            chemistry[i] = sc.nextDouble();

            if (chemistry[i] < 0 || chemistry[i] > 100) {
                System.out.println("Invalid marks. Enter marks between 0 and 100.");
                i--;
                continue;
            }

            System.out.print("Enter Maths marks: ");
            maths[i] = sc.nextDouble();

            if (maths[i] < 0 || maths[i] > 100) {
                System.out.println("Invalid marks. Enter marks between 0 and 100.");
                i--;
                continue;
            }

            // Calculate percentage
            percentage[i] = (physics[i] + chemistry[i] + maths[i]) / 3;

            // Calculate grade
            if (percentage[i] >= 80) {
                grade[i] = "A";
            } else if (percentage[i] >= 70) {
                grade[i] = "B";
            } else if (percentage[i] >= 60) {
                grade[i] = "C";
            } else if (percentage[i] >= 50) {
                grade[i] = "D";
            } else if (percentage[i] >= 40) {
                grade[i] = "E";
            } else {
                grade[i] = "R";
            }
        }

        // Display student results
        System.out.println("\nStudent Results");

        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + physics[i]);
            System.out.println("Chemistry: " + chemistry[i]);
            System.out.println("Maths: " + maths[i]);
            System.out.printf("Percentage: %.2f%%%n", percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }

        sc.close();
    }
}