package Assignment5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ScoreReport {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner console = new Scanner(System.in);
        Scanner fileScanner = null;

        while (fileScanner == null){
            System.out.print("Input file name? ");
            String fileName = console.nextLine();
            
            try {
                fileScanner = new Scanner(new File(fileName));
            } catch (FileNotFoundException e) {
                System.out.println("File not found. Please try again.");
            }
        }

        System.out.println();

        int studentCount = 0;

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }

            Scanner lineScanner = new Scanner(line);
            if (lineScanner.hasNext()) {
                String name = lineScanner.next();

                double sum = 0;
                int scoreCount = 0;

                while (lineScanner.hasNextDouble()) {
                    sum += lineScanner.nextDouble();
                    scoreCount++;
                }

                if (scoreCount > 0) {
                    double average = sum / scoreCount;
                    System.out.printf("%-10s %.2f\n", name, average);
                    studentCount++;
                }
            }
            lineScanner.close();
        }
        System.out.println();
        System.out.println("Students reported: " + studentCount);

        fileScanner.close();
        console.close();
    }
}