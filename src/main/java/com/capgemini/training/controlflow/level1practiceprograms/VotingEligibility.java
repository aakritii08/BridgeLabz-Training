
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Checks whether a person is eligible to vote based on their age.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class VotingEligibility {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read age from the user
        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Check whether the person is eligible to vote
        if (age >= 18) {

            // Display message if the person can vote
            System.out.println("The person's age is " + age
                    + " and can vote.");

        } else {

            // Display message if the person cannot vote
            System.out.println("The person's age is " + age
                    + " and cannot vote.");
        }

        // Close Scanner
        input.close();
    }
}
