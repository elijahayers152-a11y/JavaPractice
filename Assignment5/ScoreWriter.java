package Assignment5;

import java.io.*;
import java.util.*;

public class ScoreWriter {
    public static final String OUTPUT_FILE = "scores.txt";
    public static final String QUIT = "quit";
    
    public static void main(String[] args) throws FileNotFoundException {
        printIntro();

        Scanner console = new Scanner(System.in);
        PrintStream output = new PrintStream(new FileOutputStream(OUTPUT_FILE));

        int count = 0;
        String name = getName(console);
        while (!name.equalsIgnoreCase(QUIT)) {
            writeStudent(console, output, name);
            count++;
            name = getName(console);
        }

        output.close();
        System.out.println();
        System.out.println(count + " student record(s) written to " + OUTPUT_FILE);
    }

    private static void writeStudent(Scanner console, PrintStream output, String name) {
        System.out.print("Midterm score: ");
        int midterm = console.nextInt();
        if (midterm < 0 || midterm > 100) {
            System.out.println("Invalid score. Please enter a score between 0 and 100.");
            return;
        }
        int midterm1 = console.nextInt();
        System.out.print("Final score: ");
        int finalScore = console.nextInt();

        output.println(name + " " + midterm1 + " " + finalScore);
    }

    public static void printIntro() {
        System.out.println("This program records each student's midterm and final exam scores in " + OUTPUT_FILE + ".");
        System.out.println("Enter each student's name (one word), then the two scores (0-100).");
        System.out.println("Enter '" + QUIT + "' as a name when you are finished.");
        System.out.println();
    }

    public static String getName(Scanner console) {
        System.out.print("Student name (or " + QUIT + " ): ");
        return console.next();
    }
}
