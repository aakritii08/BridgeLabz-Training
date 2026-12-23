package com.capgemini.training.programmingelement.level1practiceprograms;

import java.util.Scanner;

/**
 * Converts height in centimeters into feet and inches.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class HeightConversion {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter height in centimeters: ");
        double heightCm = input.nextDouble();

        double totalInches = heightCm / 2.54;
        int feet = (int) (totalInches / 12);
        double remainingInches = totalInches - (feet * 12);

        System.out.println("Height in feet and inches: "
                + feet + " feet " + remainingInches + " inches");

        input.close();
    }
}