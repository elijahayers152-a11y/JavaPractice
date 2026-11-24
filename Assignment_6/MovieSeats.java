package Assignment_6;

import java.util.Scanner;

public class MovieSeats {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean[][] seats = new boolean[4][6];
        int seatsTaken = 0;

        System.out.println("Reserve seats in a theater with 4 rows of 6 seats:");
        printSeatMap(seats);

        while (true) {
            System.out.print("\nRow to reserve (0 to finish): ");
            int row = scanner.nextInt();

            if (row == 0) {
                break;
            }

            System.out.print("Seat number: ");
            int seatNum = scanner.nextInt();

            if (row < 1 || row > 4 || seatNum < 1 || seatNum > 6) {
                System.out.println("There is no such seat.");
                printSeatMap(seats);
                continue;
            }

            int rowIndex = row - 1;
            int seatIndex = seatNum - 1;

            if (seats[rowIndex][seatIndex]) {
                System.out.println("That seat is already taken.");
            } else {
                seats[rowIndex][seatIndex] = true;
                seatsTaken++;
            }

            printSeatMap(seats);
        }

        System.out.println("\nSeats taken: " + seatsTaken);
        scanner.close();
    }

    private static void printSeatMap(boolean[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            System.out.print("Row " + (i + 1) + ": ");
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j]) {
                    System.out.print("X ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}
