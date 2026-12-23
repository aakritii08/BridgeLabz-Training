
package com.capgemini.training.programmingelement.practiceprograms;

import java.util.Scanner;

/**
 * Converts kilometers to miles.
 *
 * @author Aakriti
 * @since 21-12-2026
 */
public class KilometersToMiles {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double kilometers = sc.nextDouble();

        double miles = kilometers * 0.621371;

        System.out.println("Distance in miles: " + miles);

        sc.close();
    }
}
