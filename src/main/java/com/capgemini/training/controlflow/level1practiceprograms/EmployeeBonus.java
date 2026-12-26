
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Calculates the employee bonus based on years of service.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class EmployeeBonus {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read employee salary from the user
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        // Read years of service from the user
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Initialize variable to store bonus amount
        double bonus = 0.0;

        // Check whether the employee has more than 5 years of service
        if (yearsOfService > 5) {

            // Calculate 5 percent bonus
            bonus = salary * 5 / 100;

        } else {

            // No bonus is provided for 5 or fewer years of service
            bonus = 0.0;
        }

        // Display the bonus amount
        System.out.println("Employee bonus amount is: " + bonus);

        // Close Scanner
        input.close();
    }
}
