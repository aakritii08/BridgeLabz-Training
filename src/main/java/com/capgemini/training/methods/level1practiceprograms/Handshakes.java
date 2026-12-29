package com.capgemini.training.methods.level1practiceprograms;

/**
 * Calculates the maximum number of handshakes among N students.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class Handshakes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numberOfStudents = sc.nextInt();

        if (numberOfStudents < 0) {
            System.out.println("Number of students cannot be negative.");
            sc.close();
            return;
        }

        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        System.out.println("Maximum number of handshakes: " + handshakes);

        sc.close();
    }
}