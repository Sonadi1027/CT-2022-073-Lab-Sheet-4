package q1;

import java.util.Scanner;

public class Q1 {
    private double celsius;

    public Q1(double celsius) {
    }

    public void Temperature() {
        celsius = 0.0;
    }

    public void Temperature(double c) {
        celsius = c;
    }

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
