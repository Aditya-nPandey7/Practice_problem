import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        // Create a Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Ask the user for temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // Use the formula to convert Celsius to Fahrenheit
        // Note: Using 9.0/5.0 ensures floating-point division
        double fahrenheitResult = (celsius * 9.0 / 5.0) + 32;

        // Display the output in the required format
        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");

        // Close the scanner
        input.close();
    }
}