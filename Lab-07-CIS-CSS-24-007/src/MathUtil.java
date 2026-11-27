public class MathUtil {

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static long factorial(int n) {
        if (n < 0 || n > 20) {
            return -1;
        }

        long result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }

        return a;
    }

    public static long power(int base, int exponent) {
        if (exponent < 0) {
            return -1;
        }

        long result = 1;

        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }

        return result;
    }

    public static void main(String[] args) {

        System.out.println("MATH UTILITY CLASS");
        System.out.println("------------------");

        System.out.println("PRIME NUMBER TESTS");
        System.out.println("Is 2 prime? " + isPrime(2));
        System.out.println("Is 9 prime? " + isPrime(9));
        System.out.println("Is 17 prime? " + isPrime(17));
        System.out.println("Is 25 prime? " + isPrime(25));

        System.out.println();

        System.out.println("FACTORIAL TESTS");
        System.out.println("5! = " + factorial(5));
        System.out.println("0! = " + factorial(0));
        System.out.println("3! = " + factorial(3));
        System.out.println("6! = " + factorial(6));

        System.out.println();

        System.out.println("GCD TESTS");
        System.out.println("GCD of 12 and 8 = " + gcd(12, 8));
        System.out.println("GCD of 20 and 15 = " + gcd(20, 15));
        System.out.println("GCD of 18 and 12 = " + gcd(18, 12));
        System.out.println("GCD of 7 and 3 = " + gcd(7, 3));

        System.out.println();

        System.out.println("POWER TESTS");
        System.out.println("2^3 = " + power(2, 3));
        System.out.println("3^2 = " + power(3, 2));
        System.out.println("5^2 = " + power(5, 2));
        System.out.println("10^0 = " + power(10, 0));
    }
}