
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Calculates the bonus amount for an employee based on years of service.
 * Employees with more than 5 years of service receive a 5% bonus.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class EmployeeBonus {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Check whether the salary and years of service are valid
        if (salary < 0 || yearsOfService < 0) {
            System.out.println("Please enter valid salary and years of service.");
        } else {

            // Calculate bonus only for employees with more than 5 years of service
            if (yearsOfService > 5) {
                double bonus = salary * 0.05;
                System.out.println("Bonus amount: " + bonus);
            } else {
                System.out.println("No bonus applicable.");
            }
        }

        // Close Scanner
        input.close();
    }
}
