import java.util.Scanner;
import java.util.Arrays;

public class LinearSearch {

    // Searches for a value in an array
    public static int indexOf(int[] data, int target) {

        for (int i = 0; i < data.length; i++) {

            if (data[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = {12, 25, 37, 48, 56, 69, 72, 84};

        System.out.println("LINEAR SEARCH");
        System.out.println("-------------");

        System.out.println("Array: " + Arrays.toString(numbers));

        System.out.print("Enter number to search for: ");
        int target = input.nextInt();

        int position = indexOf(numbers, target);

        if (position != -1) {
            System.out.println("Number found!");
            System.out.println("Array index: " + position);
            System.out.println("Position: " + (position + 1));
        } else {
            System.out.println("Number not found in the array.");
        }

        input.close();
    }
}