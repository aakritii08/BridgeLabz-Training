
package com.capgemini.training.strings.level2practiceprograms;

/**
 * Program to generate student marks, calculate total,
 * average, percentage and assign grades with remarks.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Random;

public class StudentScorecard {

    // Generate random marks between 10 and 99
    public static int generateMarks(Random random) {
        return random.nextInt(90) + 10;
    }

    // Calculate total marks
    public static int calculateTotal(int physics, int chemistry, int maths) {
        return physics + chemistry + maths;
    }

    // Calculate average
    public static double calculateAverage(int total) {
        return total / 3.0;
    }

    // Calculate percentage
    public static double calculatePercentage(int total) {
        return (total / 300.0) * 100;
    }

    // Assign grade based on percentage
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

    // Get remark based on grade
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

    // Generate scorecard data
    public static String[][] generateScorecard() {

        Random random = new Random();

        int physics = generateMarks(random);
        int chemistry = generateMarks(random);
        int maths = generateMarks(random);

        int total = calculateTotal(physics, chemistry, maths);
        double average = calculateAverage(total);
        double percentage = calculatePercentage(total);

        String grade = calculateGrade(percentage);
        String remark = getRemark(grade);

        String[][] scorecard = new String[8][2];

        scorecard[0][0] = "Physics";
        scorecard[0][1] = String.valueOf(physics);

        scorecard[1][0] = "Chemistry";
        scorecard[1][1] = String.valueOf(chemistry);

        scorecard[2][0] = "Mathematics";
        scorecard[2][1] = String.valueOf(maths);

        scorecard[3][0] = "Total";
        scorecard[3][1] = String.valueOf(total);

        scorecard[4][0] = "Average";
        scorecard[4][1] = String.format("%.2f", average);

        scorecard[5][0] = "Percentage";
        scorecard[5][1] = String.format("%.2f%%", percentage);

        scorecard[6][0] = "Grade";
        scorecard[6][1] = grade;

        scorecard[7][0] = "Remark";
        scorecard[7][1] = remark;

        return scorecard;
    }

    // Display student scorecard
    public static void displayScorecard(String[][] scorecard) {

        System.out.println("\nStudent Scorecard");
        System.out.println("--------------------------------");

        System.out.println("Subject\t\tMarks");
        System.out.println("--------------------------------");

        for (int i = 0; i < scorecard.length; i++) {

            System.out.println(
                    scorecard[i][0] + "\t\t" + scorecard[i][1]
            );
        }
    }

    public static void main(String[] args) {

        String[][] scorecard = generateScorecard();

        displayScorecard(scorecard);
    }
}
