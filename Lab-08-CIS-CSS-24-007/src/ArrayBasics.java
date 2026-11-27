import java.util.Scanner;

public class ArrayBasics {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10];

        int sum = 0;
        int maximum;
        int minimum;
        int aboveAverage = 0;

        System.out.println("ENTER 10 INTEGER VALUES");
        System.out.println("-----------------------");

        // Read ten numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();

            sum += numbers[i];
        }

        // Calculate average
        double average = (double) sum / numbers.length;

        // Initialise maximum and minimum
        maximum = numbers[0];
        minimum = numbers[0];

        // Find maximum, minimum and values above average
        for (int number : numbers) {

            if (number > maximum) {
                maximum = number;
            }

            if (number < minimum) {
                minimum = number;
            }

            if (number > average) {
                aboveAverage++;
            }
        }

        System.out.println("\nARRAY ANALYSIS");
        System.out.println("--------------");

        System.out.println("Sum: " + sum);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Maximum: " + maximum);
        System.out.println("Minimum: " + minimum);
        System.out.println("Values above average: " + aboveAverage);

        input.close();
    }
}