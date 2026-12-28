package com.capgemini.training.array.level2practiceprograms;

/**
 * Calculates employee bonuses based on years of service
 * and displays the old salary, bonus, and new salary.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class EmployeeBonus {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalEmployees = 10;

        double[][] employeeData = new double[totalEmployees][2];
        double[][] salaryDetails = new double[totalEmployees][2];

        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        // Input salary and years of service
        for (int i = 0; i < employeeData.length; i++) {

            System.out.println("\nEmployee " + (i + 1));

            System.out.print("Enter salary: ");

            if (!sc.hasNextDouble()) {
                System.err.println("Invalid salary! Please enter a valid number.");
                sc.next();
                i--;
                continue;
            }

            double salary = sc.nextDouble();

            if (salary <= 0) {
                System.err.println("Invalid salary! Salary must be greater than zero.");
                i--;
                continue;
            }

            System.out.print("Enter years of service: ");

            if (!sc.hasNextDouble()) {
                System.err.println("Invalid service period! Please enter a valid number.");
                sc.next();
                i--;
                continue;
            }

            double yearsOfService = sc.nextDouble();

            if (yearsOfService < 0) {
                System.err.println("Invalid service period! Years cannot be negative.");
                i--;
                continue;
            }

            employeeData[i][0] = salary;
            employeeData[i][1] = yearsOfService;
        }

        // Calculate bonus and new salary
        for (int i = 0; i < employeeData.length; i++) {

            double oldSalary = employeeData[i][0];
            double yearsOfService = employeeData[i][1];

            double bonusPercentage;

            if (yearsOfService > 5) {
                bonusPercentage = 0.05;
            } else {
                bonusPercentage = 0.02;
            }

            double bonus = oldSalary * bonusPercentage;
            double newSalary = oldSalary + bonus;

            salaryDetails[i][0] = bonus;
            salaryDetails[i][1] = newSalary;

            totalBonus = totalBonus + bonus;
            totalOldSalary = totalOldSalary + oldSalary;
            totalNewSalary = totalNewSalary + newSalary;
        }

        // Display employee salary details
        System.out.println("\nEmployee Salary Details:");

        for (int i = 0; i < employeeData.length; i++) {

            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Old Salary: " + employeeData[i][0]);
            System.out.println("Years of Service: " + employeeData[i][1]);
            System.out.println("Bonus: " + salaryDetails[i][0]);
            System.out.println("New Salary: " + salaryDetails[i][1]);
        }

        // Display company totals
        System.out.println("\nCompany Salary Summary:");
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total Bonus Payout: " + totalBonus);
        System.out.println("Total New Salary: " + totalNewSalary);

        sc.close();
    }
}