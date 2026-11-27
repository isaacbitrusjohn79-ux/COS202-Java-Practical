
public class ArmstrongNumbers {
    public static void main(String[] args) {

        System.out.println("ARMSTRONG NUMBERS BETWEEN 100 AND 999");
        System.out.println("--------------------------------------");

        for (int number = 100; number <= 999; number++) {

            int original = number;
            int sum = 0;

            while (original > 0) {
                int digit = original % 10;
                sum += digit * digit * digit;
                original /= 10;
            }

            if (sum == number) {
                System.out.print(number + " ");
            }
        }

        System.out.println();
    }
}
