import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ReportFile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try (PrintWriter output =
                 new PrintWriter(new FileWriter("names.txt"))) {

            System.out.println("Enter five names:");

            for (int i = 1; i <= 5; i++) {
                System.out.print("Enter name " + i + ": ");
                String name = input.nextLine();

                output.println(i + ". " + name);
            }

            System.out.println("Five names saved successfully to names.txt.");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        input.close();
    }
}