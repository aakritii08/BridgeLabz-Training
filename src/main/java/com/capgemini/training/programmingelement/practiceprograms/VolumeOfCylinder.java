
package com.capgemini.training.programmingelement.practiceprograms;

import java.util.Scanner;

/**
 * Calculates the volume of a cylinder.
 *
 * @author Aakriti
 * @since 20-12-2026
 */
public class VolumeOfCylinder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        System.out.print("Enter height: ");
        double height = sc.nextDouble();

        double volume = 3.14 * radius * radius * height;

        System.out.println("Volume of Cylinder: " + volume);

        sc.close();
    }
}
