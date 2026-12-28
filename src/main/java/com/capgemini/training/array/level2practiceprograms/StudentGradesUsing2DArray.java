package com.capgemini.training.array.level2practiceprograms;

/**
 * Calculates student percentages and grades using a two-dimensional array.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class StudentGradesUsing2DArray {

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

        // Columns: 0 = Physics, 1 = Chemistry, 2 = Maths
        double[][] marks = new double[number][3];

        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Input marks for each student
        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Physics marks: ");
            marks[i][0] = sc.nextDouble();

            if (marks[i][0] < 0 || marks[i][0] > 100) {
                System.out.println("Invalid marks. Enter marks between 0 and 100.");
                i--;
                continue;
            }

            System.out.print("Enter Chemistry marks: ");
            marks[i][1] = sc.nextDouble();

            if (marks[i][1] < 0 || marks[i][1] > 100) {
                System.out.println("Invalid marks. Enter marks between 0 and 100.");
                i--;
                continue;
            }

            System.out.print("Enter Maths marks: ");
            marks[i][2] = sc.nextDouble();

            if (marks[i][2] < 0 || marks[i][2] > 100) {
                System.out.println("Invalid marks. Enter marks between 0 and 100.");
                i--;
                continue;
            }

            // Calculate percentage
            percentage[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3;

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
            System.out.println("Physics: " + marks[i][0]);
            System.out.println("Chemistry: " + marks[i][1]);
            System.out.println("Maths: " + marks[i][2]);
            System.out.printf("Percentage: %.2f%%%n", percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }

        sc.close();
    }
}