package com.capgemini.training.array.level1practiceprograms;

/**
 * Checks the voting eligibility of 10 students based on their ages.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class StudentVotingEligibility {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalStudents = 10;
        int[] ages = new int[totalStudents];

        // Input ages of students
        for (int i = 0; i < ages.length; i++) {

            System.out.print("Enter age of student " + (i + 1) + ": ");

            if (!sc.hasNextInt()) {
                System.err.println("Invalid input! Please enter a valid integer age.");
                System.exit(1);
            }

            ages[i] = sc.nextInt();

            if (ages[i] < 0) {
                System.err.println("Invalid age! Age cannot be negative.");
                System.exit(1);
            }
        }

        // Check voting eligibility
        System.out.println("\nVoting Eligibility:");

        for (int i = 0; i < ages.length; i++) {

            if (ages[i] >= 18) {
                System.out.println("Student " + (i + 1) + " can vote.");
            } else {
                System.out.println("Student " + (i + 1) + " cannot vote.");
            }
        }

        sc.close();
    }
}