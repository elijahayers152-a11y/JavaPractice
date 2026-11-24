package Lab7_1;

import java.util.Scanner;

public class Error {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.print("How many days? ");
        int numDays = console.nextInt();
        int[] temps = new int[numDays];
        int sum = 0;
        for (int i = 0; i < numDays; i++) {
            System.out.print("high temp: ");
            temps[i] = console.nextInt();
            sum += temps[i];
        }
        System.out.println("Average = " + sum / numDays);
    }
}
