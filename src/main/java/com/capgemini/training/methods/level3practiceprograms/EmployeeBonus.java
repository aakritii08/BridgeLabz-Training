
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Generates employee salary and experience data,
 * calculates bonuses, and displays salary totals.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

public class EmployeeBonus {

    public static double[][] generateEmployeeData(int count) {

        double[][] employees = new double[count][2];

        for (int i = 0; i < count; i++) {

            // Generate salary between 10000 and 99999
            employees[i][0] = (int) (Math.random() * 90000) + 10000;

            // Generate experience between 1 and 10 years
            employees[i][1] = (int) (Math.random() * 10) + 1;
        }

        return employees;
    }

    public static double[][] calculateNewSalaryAndBonus(
            double[][] employees) {

        double[][] results = new double[employees.length][2];

        for (int i = 0; i < employees.length; i++) {

            double oldSalary = employees[i][0];
            double experience = employees[i][1];

            double bonusRate;

            if (experience > 5) {
                bonusRate = 0.05;
            } else {
                bonusRate = 0.02;
            }

            double bonus = oldSalary * bonusRate;
            double newSalary = oldSalary + bonus;

            results[i][0] = newSalary;
            results[i][1] = bonus;
        }

        return results;
    }

    public static void displaySalaryDetails(
            double[][] employees, double[][] results) {

        double totalOldSalary = 0;
        double totalNewSalary = 0;
        double totalBonus = 0;

        System.out.printf("%-10s %-15s %-12s %-15s %-12s%n",
                "Employee", "Old Salary", "Experience",
                "New Salary", "Bonus");

        System.out.println(
                "--------------------------------------------------------------------------");

        for (int i = 0; i < employees.length; i++) {

            double oldSalary = employees[i][0];
            double experience = employees[i][1];
            double newSalary = results[i][0];
            double bonus = results[i][1];

            System.out.printf("%-10d %-15.2f %-12.0f %-15.2f %-12.2f%n",
                    i + 1, oldSalary, experience, newSalary, bonus);

            totalOldSalary += oldSalary;
            totalNewSalary += newSalary;
            totalBonus += bonus;
        }

        System.out.println(
                "--------------------------------------------------------------------------");

        System.out.printf("Total Old Salary: %.2f%n", totalOldSalary);
        System.out.printf("Total New Salary: %.2f%n", totalNewSalary);
        System.out.printf("Total Bonus: %.2f%n", totalBonus);
    }

    public static void main(String[] args) {

        int numberOfEmployees = 10;

        double[][] employees =
                generateEmployeeData(numberOfEmployees);

        double[][] results =
                calculateNewSalaryAndBonus(employees);

        displaySalaryDetails(employees, results);
    }
}
