/*
 * MIT 6.092 - Assignment 2: FooCorporation
 *
 * Computes weekly pay for hourly employees.
 * Rules:
 *   - Pay = hoursWorked * basePay for each hour up to 40.
 *   - For every hour over 40: overtime paid at basePay * 1.5.
 *   - basePay must be >= minimum wage ($8.00/hour), else print an error.
 *   - hoursWorked must not exceed 60, else print an error.
 */
public class FooCorporation {

    static final double MINIMUM_WAGE = 8.00;
    static final double MAX_HOURS = 60;
    static final double OVERTIME_THRESHOLD = 40;
    static final double OVERTIME_MULTIPLIER = 1.5;

    /**
     * Prints the total weekly pay for one employee, or an error if the base
     * pay is below minimum wage or the hours worked exceed the maximum.
     */
    public static void computePay(double basePay, int hoursWorked) {
        if (basePay < MINIMUM_WAGE) {
            System.out.println("Error: base pay ($" + basePay
                    + ") is below the minimum wage of $" + MINIMUM_WAGE + ".");
            return;
        }
        if (hoursWorked > MAX_HOURS) {
            System.out.println("Error: hours worked (" + hoursWorked
                    + ") exceeds the maximum of " + (int) MAX_HOURS + " hours.");
            return;
        }

        double totalPay;
        if (hoursWorked <= OVERTIME_THRESHOLD) {
            totalPay = hoursWorked * basePay;
        } else {
            double overtimeHours = hoursWorked - OVERTIME_THRESHOLD;
            totalPay = OVERTIME_THRESHOLD * basePay
                    + overtimeHours * basePay * OVERTIME_MULTIPLIER;
        }

        System.out.println("Total pay: $" + totalPay);
    }

    public static void main(String[] arguments) {
        // Employee 1: $7.50 base, 35 hours -> error (below minimum wage)
        System.out.print("Employee 1 ($7.50, 35h): ");
        computePay(7.50, 35);

        // Employee 2: $8.20 base, 47 hours -> 40*8.20 + 7*8.20*1.5 = 414.1
        System.out.print("Employee 2 ($8.20, 47h): ");
        computePay(8.20, 47);

        // Employee 3: $10.00 base, 73 hours -> error (exceeds 60 hours)
        System.out.print("Employee 3 ($10.00, 73h): ");
        computePay(10.00, 73);
    }
}
