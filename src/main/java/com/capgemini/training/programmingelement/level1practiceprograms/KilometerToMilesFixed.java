package com.capgemini.training.programmingelement.level1practiceprograms;

/**
 * Converts a fixed distance in kilometers to miles.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class KilometerToMilesFixed {

    public static void main(String[] args) {

        double kilometers = 10.8;
        double miles = kilometers / 1.6;

        System.out.println("Distance in kilometers: " + kilometers);
        System.out.println("Distance in miles: " + miles);
    }
}