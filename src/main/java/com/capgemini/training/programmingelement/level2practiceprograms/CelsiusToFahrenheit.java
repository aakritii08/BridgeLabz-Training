package com.capgemini.training.programmingelement.level2practiceprograms;

import java.util.Scanner;

/**
 * Converts temperature from Celsius to Fahrenheit.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class CelsiusToFahrenheit {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheitResult = (celsius * 9.0 / 5.0) + 32;

        System.out.println("The " + celsius + " Celsius is "
                + fahrenheitResult + " Fahrenheit");

        input.close();
    }
}