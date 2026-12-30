
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Generates student scores, calculates totals, averages,
 * percentages, grades, and remarks.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class StudentScorecard {

    public static int[][] generateScores(int numberOfStudents) {

        int[][] scores = new int[numberOfStudents][3];

        for (int i = 0; i < numberOfStudents; i++) {

            for (int j = 0; j < 3; j++) {

                // Generate random two-digit marks from 10 to 99
                scores[i][j] = (int) (Math.random() * 90) + 10;
            }
        }

        return scores;
    }

    public static double[][] calculateResults(int[][] scores) {

        double[][] results = new double[scores.length][3];

        for (int i = 0; i < scores.length; i++) {

            int total = 0;

            for (int j = 0; j < 3; j++) {
                total += scores[i][j];
            }

            double average = total / 3.0;
            double percentage = (total / 300.0) * 100;

            results[i][0] = total;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }

        return results;
    }

    public static String calculateGrade(double percentage) {

        if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else if (percentage >= 40) {
            return "E";
        } else {
            return "R";
        }
    }

    public static String getRemark(String grade) {

        switch (grade) {
            case "A":
                return "Excellent";
            case "B":
                return "Very Good";
            case "C":
                return "Good";
            case "D":
                return "Average";
            case "E":
                return "Below Average";
            default:
                return "Needs Improvement";
        }
    }

    public static void displayScorecard(
            int[][] scores, double[][] results) {

        System.out.printf(
                "%-10s %-10s %-10s %-10s %-10s %-12s %-12s %-10s %-20s%n",
                "Student", "Subject1", "Subject2", "Subject3",
                "Total", "Average", "Percentage", "Grade", "Remark");

        System.out.println(
                "---------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < scores.length; i++) {

            String grade = calculateGrade(results[i][2]);
            String remark = getRemark(grade);

            System.out.printf(
                    "%-10d %-10d %-10d %-10d %-10.0f %-12.2f %-12.2f %-10s %-20s%n",
                    i + 1,
                    scores[i][0],
                    scores[i][1],
                    scores[i][2],
                    results[i][0],
                    results[i][1],
                    results[i][2],
                    grade,
                    remark
            );
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Number of students must be positive.");
            sc.close();
            return;
        }

        int[][] scores = generateScores(numberOfStudents);

        double[][] results = calculateResults(scores);

        displayScorecard(scores, results);

        sc.close();
    }
}
