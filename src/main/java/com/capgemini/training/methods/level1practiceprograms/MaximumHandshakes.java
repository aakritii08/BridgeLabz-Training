package com.capgemini.training.methods.level1practiceprograms;

/**
 * Calculates the maximum number of handshakes among N students.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class MaximumHandshakes {

    // Method to calculate maximum handshakes
    public static int calculateHandshakes(int numberOfStudents) {

        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        return handshakes;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numberOfStudents = sc.nextInt();

        if (numberOfStudents < 0) {
            System.out.println("Number of students cannot be negative.");
            sc.close();
            return;
        }

        int totalHandshakes = calculateHandshakes(numberOfStudents);

        System.out.println("Maximum number of handshakes: " + totalHandshakes);

        sc.close();
    }
}