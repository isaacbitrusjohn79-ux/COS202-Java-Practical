
import java.util.Scanner;

public class StringComparison {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String first = input.nextLine();

        System.out.print("Enter second word: ");
        String second = input.nextLine();

        System.out.println("\nSTRING COMPARISON");
        System.out.println("-----------------");

        System.out.println("Equal: " + first.equals(second));

        System.out.println("Equal ignoring case: "
                + first.equalsIgnoreCase(second));

        int result = first.compareToIgnoreCase(second);

        if (result < 0) {
            System.out.println(first + " comes first alphabetically.");
        } else if (result > 0) {
            System.out.println(second + " comes first alphabetically.");
        } else {
            System.out.println("Both words are alphabetically equal.");
        }

        input.close();
    }
}
