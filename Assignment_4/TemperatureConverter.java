package Assignment_4;

import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double temperature = 0;
        char type = ' ';

            while (true) {
                System.out.print("Enter the temperature value: ");
                if (scanner.hasNextDouble()) {
                    temperature = scanner.nextDouble();
                    break;
                } else {
                    System.out.println("Invalid temperature value. Please enter a valid number.");
                }
            }

            while (true) {
                System.out.print("Enter the type of temperature (C for Celsius, F for fahrenheit): ");
                String input = scanner.next();

                if (input.length() == 1) {
                    char checkChar = input.charAt(0);
                    if (checkChar == 'C' || checkChar == 'c' || checkChar == 'F' || checkChar == 'f') {
                       type = Character.toUpperCase(checkChar);
                       break; 
                    }
                }

                System.out.println("Invalid temperature type. Please enter 'C' for Celsius or 'F' for Fahrenheit.");
            }

            if (type == 'C') {
                double fahrenheit = (temperature * 9 / 5) + 32;
                System.out.printf("%.2fC is equal to %.2fF\n", temperature, fahrenheit);
            } else {
                double celsius = (temperature - 32) * 5 / 9;
                System.out.printf("%.2fF is equal to %.2fC\n", temperature, celsius);
            }
            scanner.close();
        
    }
    
}
