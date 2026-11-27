
public class SimpleMethods {

    // Returns the cube of a number
    public static int cube(int number) {
        return number * number * number;
    }

    // Checks whether a number is odd
    public static boolean isOdd(int number) {
        return number % 2 != 0;
    }

    // Returns the largest of three numbers
    public static int maxOfThree(int a, int b, int c) {
        int largest = a;

        if (b > largest) {
            largest = b;
        }

        if (c > largest) {
            largest = c;
        }

        return largest;
    }

    public static void main(String[] args) {

        System.out.println("SIMPLE METHODS TEST");

        System.out.println("Cube of 3: " + cube(3));

        System.out.println("Is 7 odd? " + isOdd(7));

        System.out.println("Largest of 12, 25 and 18: "
                + maxOfThree(12, 25, 18));
    }
}
