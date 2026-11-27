import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileTotals {
    public static void main(String[] args) {
        File file = new File("scores.txt");

        try (Scanner input = new Scanner(file)) {
            int sum = 0;
            int largest = Integer.MIN_VALUE;
            int count = 0;

            while (input.hasNextInt()) {
                int score = input.nextInt();

                sum += score;

                if (score > largest) {
                    largest = score;
                }

                count++;
            }

            if (count > 0) {
                double average = (double) sum / count;

                System.out.println("SCORES ANALYSIS");
                System.out.println("----------------");
                System.out.println("Number of scores: " + count);
                System.out.println("Total sum: " + sum);
                System.out.println("Largest score: " + largest);
                System.out.printf("Average score: %.2f%n", average);
            } else {
                System.out.println("No scores found in the file.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: scores.txt was not found.");
        }
    }
}