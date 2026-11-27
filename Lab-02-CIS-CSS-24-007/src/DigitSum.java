
public class DigitSum {
    public static void main(String[] args) {

        int number = 472;

        int hundreds = number / 100;
        int tens = (number / 10) % 10;
        int units = number % 10;

        int sum = hundreds + tens + units;

        System.out.println("NUMBER: " + number);
        System.out.println("Sum of digits: " + sum);
    }
}

