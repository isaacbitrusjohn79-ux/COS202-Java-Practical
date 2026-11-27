public class TemperatureMethods {

    // Converts Celsius to Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    // Converts Fahrenheit to Celsius
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    public static void main(String[] args) {

        System.out.println("CELSIUS TO FAHRENHEIT TABLE");
        System.out.println("---------------------------");
        System.out.printf("%-15s %-15s%n", "Celsius", "Fahrenheit");

        for (int celsius = 0; celsius <= 100; celsius += 10) {
            double fahrenheit = celsiusToFahrenheit(celsius);

            System.out.printf("%-15d %-15.2f%n",
                    celsius, fahrenheit);
        }

        System.out.println();
        System.out.println("CONVERSION CHECK");
        System.out.println("100 Fahrenheit = "
                + String.format("%.2f",
                fahrenheitToCelsius(100)) + " Celsius");
    }
}