import java.util.Arrays;

public class ReverseAndCopy {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("ORIGINAL ARRAY");
        System.out.println(Arrays.toString(numbers));

        // Print array in reverse order
        System.out.println("\nARRAY IN REVERSE ORDER");

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        // Create a reversed copy
        int[] reversed = new int[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            reversed[i] = numbers[numbers.length - 1 - i];
        }

        System.out.println("\n\nREVERSED COPY");
        System.out.println(Arrays.toString(reversed));

        System.out.println("\nORIGINAL ARRAY AFTER COPYING");
        System.out.println(Arrays.toString(numbers));
    }
}