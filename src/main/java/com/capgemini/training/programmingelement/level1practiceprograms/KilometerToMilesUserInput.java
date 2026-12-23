package com.capgemini.training.programmingelement.level1practiceprograms;

import java.util.Scanner;

/**
 * Converts a user-entered distance in kilometers to miles.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class KilometerToMilesUserInput {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double kilometers = input.nextDouble();

        double miles = kilometers / 1.6;

        System.out.println("Distance in miles: " + miles);

        input.close();
    }
}