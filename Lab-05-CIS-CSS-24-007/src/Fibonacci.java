
public class Fibonacci {
    public static void main(String[] args) {

        int first = 0;
        int second = 1;

        System.out.println("FIRST 20 FIBONACCI NUMBERS");

        for (int i = 1; i <= 20; i++) {
            System.out.print(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }

        System.out.println();
    }
}

