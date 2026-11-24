package Assignment_7;

import java.io.File;
import java.util.Scanner;

public class LibraryMain {
    public static void main(String[] args) {
        System.out.println("This program reads a library catalog file and lists the books that are running low.");
        System.out.println("A book is low when fewer than 2 copies are available.\n");

        Scanner console = new Scanner(System.in);
        File file = null;

        while (true) {
            System.out.print("Catalog file name? ");
            file = new File(console.nextLine().trim());
            if (file.exists() && !file.isDirectory()) {
                break;
            }
            System.out.println("File not found. Try again.");
        }

        try (Scanner fileScanner = new Scanner(file)) {
            if (fileScanner.hasNextLine()) fileScanner.nextLine();

            int totalBooks = 0;
            int lowBooks = 0;

            System.out.println("\nBooks running low:");

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                String title = parts[0].trim();
                int total = Integer.parseInt(parts[1].trim());
                int checkedOut = Integer.parseInt(parts[2].trim());

                Book book = new Book(title, total, checkedOut);
                totalBooks++;

                if (book.getAvailable() < 2) {
                    System.out.println(" " + book);
                    lowBooks++;
                }
            }

            System.out.printf("\n%d books in the catalog, %d running low.\n", totalBooks, lowBooks);
        } catch (Exception e) {
            System.out.println("Error reading the file.");
        }
    }
}
