import java.util.Scanner;

public class SumAndAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int count = 0;
        int sum = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        System.out.println("Enter marks (-1 to stop): ");

        int mark = input.nextInt();

        while (mark != -1) {

            sum += mark;
            count++;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }

            mark = input.nextInt();
        }

        if (count > 0) {
            double average = (double) sum / count;

            System.out.println("\nMARKS ANALYSIS");
            System.out.println("Number of marks: " + count);
            System.out.println("Total sum: " + sum);
            System.out.printf("Average: %.2f%n", average);
            System.out.println("Highest mark: " + highest);
            System.out.println("Lowest mark: " + lowest);

        } else {
            System.out.println("No marks entered.");
        }

        input.close();
    }
}
