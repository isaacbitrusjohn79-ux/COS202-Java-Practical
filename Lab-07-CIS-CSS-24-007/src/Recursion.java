public class Recursion {

    // Sum of the first n integers
    public static int sum(int n) {
        if (n <= 0) {
            return 0;
        }

        return n + sum(n - 1);
    }

    // Calculates power recursively
    public static long power(int base, int exponent) {
        if (exponent == 0) {
            return 1;
        }

        return base * power(base, exponent - 1);
    }

    // Reverses a string using substring()
    public static String reverse(String text) {
        if (text.length() <= 1) {
            return text;
        }

        return reverse(text.substring(1)) + text.charAt(0);
    }

    public static void main(String[] args) {

        System.out.println("RECURSION TEST");
        System.out.println("--------------");

        System.out.println("Sum of first 5 integers: " + sum(5));
        System.out.println("Sum of first 10 integers: " + sum(10));

        System.out.println("2 raised to power 5: " + power(2, 5));
        System.out.println("3 raised to power 3: " + power(3, 3));

        System.out.println("Reverse of JAVA: " + reverse("JAVA"));
        System.out.println("Reverse of BITRUS: " + reverse("BITRUS"));
    }
}