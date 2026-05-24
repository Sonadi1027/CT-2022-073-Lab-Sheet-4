package q2;

import java.util.Scanner;

public class Q2 {

    static class Temperature {

        // Private data member
        private double celsius;

        // No-Arg Constructor
        public Temperature() {
            celsius = 0.0;
        }

        // Parameterized Constructor
        public Temperature(double c) {
            celsius = c;
        }

        // Getter method - return Celsius
        public double toCelsius() {
            return celsius;
        }

        // Getter method - return Fahrenheit
        public double toFahrenheit() {
            return (celsius * 9 / 5) + 32;
        }

        // Setter method - set Celsius
        public void setCelsius(double c) {
            celsius = c;
        }

        // Setter method - set Fahrenheit
        public void setFahrenheit(double f) {
            celsius = (f - 32) * 5 / 9;
        }
    }

    public static class Main {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            // Accept temperature in Fahrenheit
            System.out.print("Enter temperature in Fahrenheit: ");
            double f = input.nextDouble();

            // Create object
            Temperature temp = new Temperature();

            // Set Fahrenheit value
            temp.setFahrenheit(f);

            // Display Celsius value
            System.out.println("Temperature in Celsius: "
                    + temp.toCelsius());

            input.close();
        }
    }
}