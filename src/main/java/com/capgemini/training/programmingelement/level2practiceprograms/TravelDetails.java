package com.capgemini.training.programmingelement.level2practiceprograms;

import java.util.Scanner;

/**
 * Calculates and displays travel details using user input.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class TravelDetails {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from starting city to via city (miles): ");
        double fromToVia = input.nextDouble();

        System.out.print("Enter distance from via city to destination (miles): ");
        double viaToFinalCity = input.nextDouble();

        System.out.print("Enter time taken (hours): ");
        double timeTaken = input.nextDouble();

        double totalDistance = fromToVia + viaToFinalCity;
        double averageSpeed = totalDistance / timeTaken;

        System.out.println("\nTravel Details");
        System.out.println("Name: " + name);
        System.out.println("Route: " + fromCity + " via "
                + viaCity + " to " + toCity);
        System.out.println("Total Distance: " + totalDistance + " miles");
        System.out.println("Time Taken: " + timeTaken + " hours");
        System.out.println("Average Speed: " + averageSpeed + " miles/hour");

        input.close();
    }
}