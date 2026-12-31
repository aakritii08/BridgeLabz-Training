
package com.capgemini.training.strings.level2practiceprograms;

/**
 * Program to generate random student ages and check
 * their voting eligibility.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Random;

public class VotingEligibility {

    // Generate random ages between 10 and 99
    public static int generateAge(Random random) {
        return random.nextInt(90) + 10;
    }

    // Validate age
    public static boolean isValidAge(int age) {
        return age >= 0;
    }

    // Check voting eligibility
    public static String checkEligibility(int age) {

        if (!isValidAge(age)) {
            return "Invalid Age";
        }

        if (age >= 18) {
            return "Eligible";
        }

        return "Not Eligible";
    }

    // Generate student data in a 2D array
    public static String[][] generateStudentData(int numberOfStudents) {

        Random random = new Random();

        String[][] students = new String[numberOfStudents][3];

        for (int i = 0; i < numberOfStudents; i++) {

            int age = generateAge(random);

            students[i][0] = String.valueOf(i + 1);
            students[i][1] = String.valueOf(age);
            students[i][2] = checkEligibility(age);
        }

        return students;
    }

    // Display student information
    public static void displayStudents(String[][] students) {

        System.out.println("\nStudent ID\tAge\tEligibility");
        System.out.println("----------------------------------------");

        for (int i = 0; i < students.length; i++) {

            System.out.println(
                    students[i][0] + "\t\t"
                            + students[i][1] + "\t"
                            + students[i][2]
            );
        }
    }

    public static void main(String[] args) {

        int numberOfStudents = 10;

        String[][] students = generateStudentData(numberOfStudents);

        displayStudents(students);

        // Test negative age validation
        int testAge = -5;

        System.out.println("\nTesting negative age: " + testAge);
        System.out.println("Eligibility: " + checkEligibility(testAge));
    }
}
