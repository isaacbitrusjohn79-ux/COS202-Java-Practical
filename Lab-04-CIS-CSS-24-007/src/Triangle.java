import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first side: ");
        double a = input.nextDouble();

        System.out.print("Enter second side: ");
        double b = input.nextDouble();

        System.out.print("Enter third side: ");
        double c = input.nextDouble();

        if (a <= 0 || b <= 0 || c <= 0 ||
            a + b <= c || a + c <= b || b + c <= a) {

            System.out.println("Invalid triangle");

        } else if (a == b && b == c) {
            System.out.println("Equilateral triangle");

        } else if (a == b || a == c || b == c) {
            System.out.println("Isosceles triangle");

        } else {
            System.out.println("Scalene triangle");
        }

        input.close();
    }
}