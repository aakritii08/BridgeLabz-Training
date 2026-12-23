
package com.capgemini.training.programmingelement.practiceprograms;

import java.util.Scanner;

/**
 * Calculates the perimeter of a rectangle.
 *
 * @author Aakriti
 * @since 21-12-2026
 */
public class PerimeterOfRectangle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter width: ");
        double width = sc.nextDouble();

        double perimeter = 2 * (length + width);

        System.out.println("Perimeter of Rectangle: " + perimeter);

        sc.close();
    }
}
