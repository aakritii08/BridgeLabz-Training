
package com.capgemini.training.programmingelement.practiceprograms;

import java.util.Scanner;

/**
 * Converts Celsius temperature to Fahrenheit.
 *
 * @author Aakriti
 * @since 20-12-2026
 */
 public class CelsiusToFahrenheit {

	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Celsius value:");
		int celsius  = sc.nextInt();

		double fahrenheit = (celsius * 9/5) + 32;

		System.out.println("Fahrenheit:" + fahrenheit);

		sc.close();
	}
}
