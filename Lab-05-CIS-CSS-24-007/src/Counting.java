public class Counting {
    public static void main(String[] args) {

        System.out.println("NUMBERS FROM 1 TO 20");

        for (int i = 1; i <= 20; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\n");

        System.out.println("EVEN NUMBERS FROM 20 DOWN TO 2");

        for (int i = 20; i >= 2; i -= 2) {
            System.out.print(i + " ");
        }

        System.out.println();
    }
}