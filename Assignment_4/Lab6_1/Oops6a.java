package Assignment_4.Lab6_1;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class Oops6a {
    public static void main(String[] args) throws FileNotFoundException {
         try (Scanner input = new Scanner ("numbers.dat")) {
            int count = 0;
            while (input.hasNextInt()) {
                input.nextInt();
                count++;
            }
            System.out.println("count = " + count);
        }

    }
}
        