
import java.util.Scanner;

public class FactorialAndPowers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = input.nextInt();

        long factorial = 1;
        long power = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
            power *= 2;
        }

        System.out.println("Factorial of " + n + " = " + factorial);
        System.out.println("2 raised to power " + n + " = " + power);

        input.close();
    }
}
