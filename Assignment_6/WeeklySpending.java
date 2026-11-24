package Assignment_6;

import java.util.Scanner;

public class WeeklySpending {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        double[] expenses = new double[7];

        System.out.println("How much did you spend on each day this week?");

        for (int i = 0; i < days.length; i++) {
            System.out.print(days[i] + ": $");
            expenses[i] = scanner.nextDouble();
        }
        System.out.println("\nDay    Amount");
        System.out.println("----------------");
        for (int i = 0; i < days.length; i++) {
            System.out.printf("%-5s$%.2f\n", days[i], expenses[i]);
        }
        double totalSpent = 0;
        double maxExpense = expenses[0];
        int maxDayIndex = 0;

        for (int i = 0; i < expenses.length; i++) {
            totalSpent += expenses[i];

            if (expenses[i] > maxExpense) {
                maxExpense = expenses[i];
                maxDayIndex = i;
            }
        }

        double dailyAverage = totalSpent / 7.0;

        System.out.println();
        System.out.printf("Total spent: $%.2f\n", totalSpent);
        System.out.printf("Daily average: $%.2f\n", dailyAverage);
        System.out.printf("Highest day: %s ($%.2f)\n", days[maxDayIndex], maxExpense);

        scanner.close();
    }
}
