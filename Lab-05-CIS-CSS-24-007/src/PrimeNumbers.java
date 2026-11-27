
public class PrimeNumbers {
    public static void main(String[] args) {

        System.out.println("PRIME NUMBERS BETWEEN 1 AND 100");
        System.out.println("--------------------------------");

        for (int number = 2; number <= 100; number++) {
            boolean isPrime = true;

            for (int divisor = 2; divisor * divisor <= number; divisor++) {
                if (number % divisor == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(number + " ");
            }
        }

        System.out.println();
    }
}
