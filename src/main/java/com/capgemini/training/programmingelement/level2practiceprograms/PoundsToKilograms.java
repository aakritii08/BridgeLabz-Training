package com.capgemini.training.programmingelement.level2practiceprograms;

import java.util.Scanner;

/**
 * Converts weight from pounds to kilograms.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class PoundsToKilograms {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();

        double weightInKg = weight / 2.2;

        System.out.println("The weight of the person in pound is "
                + weight + " and in kg is " + weightInKg);

        input.close();
    }
}