
package com.capgemini.training.programmingelement.practiceprograms;

import java.util.Scanner;

/**
 * Calculates the Area of a Circle.
 *
 * @author Aakriti
 * @since 20-12-2026
 */

 public class AreaOfCircle {
    public static void main(String[] args){
	    Scanner sc = new Scanner(System.in);

		System.out.print("Enter Radius value:");
		int radius = sc.nextInt();

		double area = 3.14 * radius * radius;

        System.out.println("Area:" + area);

        sc.close();
	}
}