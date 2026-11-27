import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {

    public static int binarySearch(int[] data, int target) {

        int low = 0;
        int high = data.length - 1;
        int comparisons = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;
            comparisons++;

            if (data[mid] == target) {
                System.out.println("Comparisons made: " + comparisons);
                return mid;
            }

            if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Comparisons made: " + comparisons);
        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = {45, 12, 78, 23, 90, 34, 56, 10};

        Arrays.sort(numbers);

        System.out.println("BINARY SEARCH");
        System.out.println("-------------");
        System.out.println("Sorted array: " + Arrays.toString(numbers));

        System.out.print("Enter number to search for: ");
        int target = input.nextInt();

        int position = binarySearch(numbers, target);

        if (position != -1) {
            System.out.println("Number found!");
            System.out.println("Array index: " + position);
            System.out.println("Position: " + (position + 1));
        } else {
            System.out.println("Number not found.");
        }

        input.close();
    }
}