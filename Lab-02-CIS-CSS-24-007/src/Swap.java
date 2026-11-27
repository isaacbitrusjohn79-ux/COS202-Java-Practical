
public class Swap {
    public static void main(String[] args) {

        int first = 10;
        int second = 20;

        System.out.println("BEFORE SWAPPING");
        System.out.println("First: " + first);
        System.out.println("Second: " + second);

        int temporary = first;
        first = second;
        second = temporary;

        System.out.println("\nAFTER SWAPPING");
        System.out.println("First: " + first);
        System.out.println("Second: " + second);
    }
}
