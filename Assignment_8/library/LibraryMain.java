package Assignment_8.library;

import java.util.*;

public class LibraryMain {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        giveIntro();

        LibraryItem[] items = buildCatalog();
        printCatalog(items);

        int daysLate = getDaysLate(console);
        printFees(items, daysLate);

        console.close();
    }

    public static void giveIntro() {
        System.out.println("This programsimulates a library catalog of books, DVDs, and Magazines.");
        System.out.println("It computes the late fee of every item for a number of days late.");
        System.out.println();
    }

    public static LibraryItem[] buildCatalog() {
        LibraryItem[] items = new LibraryItem[10];
        items[0] = new Book("Building Java Programs", 4, 6, "Reges and Stepp");
        items[1] = new Book("Clean Code", 3, 3, "Robert Martin");
        items[2] = new Book("The Great Gatsby", 5, 8, "F. Scott Fitzgerald");
        items[3] = new Book("1984", 6, 7, "George Orwell");
        items[4] = new Dvd("The Matrix", 136, 3, 3);
        items[5] = new Dvd("Apollo 13", 140, 4, 1);
        items[6] = new Dvd("Inception", 148, 2, 1);
        items[7] = new Magazine("National Geographic", "Oct 2026", 5, 5);
        items[8] = new Magazine("Wired", "Sep 2026", 4, 2);
        items[9] = new Magazine("Time", "Dec 2026", 6, 2);
        return items;
    }

    public static void printCatalog(LibraryItem[] items) {
        System.out.println("The catalog:");
        for (int i = 0; i < items.length; i++) {
            System.out.println(" " + items[i]);
        }
        System.out.println();
    }

    public static int getDaysLate(Scanner console) {
        System.out.print("How many days late are the items returned? ");
        int days = console.nextInt();
        while (days < 0) {
            System.out.println("The number of days cannot be negative. Try again.");
            System.out.print("How many days late are the items returned? ");
            days = console.nextInt();
        }
        return days;
    }

    public static void printFees(LibraryItem[] items, int daysLate) {
        System.out.println();
        System.out.println("Late fees if every item is returned " + daysLate + " days late:");
        System.out.printf("%-26s %-10s %-6s %5s%n", "Title", "Type", "Loan", "Fee");

        double total = 0.0;
        for (int i = 0; i < items.length; i++) {
            double fee = items[i].getLateFee(daysLate);
            total += fee;
            System.out.printf("%-26s %-10s %2d d  %5.2f%n", items[i].getTitle(), items[i].getType(), items[i].getLoanDays(), fee);
        }
        System.out.println();
        System.out.printf("Total late fee: $%.2f%n", total);
    }
}