
package com.capgemini.training.controlflow.level3practiceprograms;

import java.util.Scanner;

/**
 * Calculates the average marks, grade and remarks based on three subjects.
 *
 * @author Aakriti
 * @since 24-12-2026
 */
public class GradeCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read marks for three subjects
        System.out.print("Enter Physics marks: ");
        double physics = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = input.nextDouble();

        System.out.print("Enter Maths marks: ");
        double maths = input.nextDouble();

        // Calculate total and average percentage
        double totalMarks = physics + chemistry + maths;
        double average = totalMarks / 3;

        char grade;
        String remarks;

        // Determine grade and remarks
        if (average >= 80) {
            grade = 'A';
            remarks = "Level 4, above agency-normalized standards";
        } else if (average >= 70) {
            grade = 'B';
            remarks = "Level 3, at agency-normalized standards";
        } else if (average >= 60) {
            grade = 'C';
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (average >= 50) {
            grade = 'D';
            remarks = "Level 1, well below agency-normalized standards";
        } else if (average >= 40) {
            grade = 'E';
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = 'R';
            remarks = "Remedial standards";
        }

        // Display the calculated results
        System.out.printf("Average Percentage: %.2f%%%n", average);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        input.close();
    }
}
