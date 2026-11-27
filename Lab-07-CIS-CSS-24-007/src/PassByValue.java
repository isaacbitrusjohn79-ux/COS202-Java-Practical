public class PassByValue {

    // Attempts to swap two numbers
    public static void swap(int a, int b) {

        int temp = a;
        a = b;
        b = temp;

        System.out.println("Inside swap method:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    public static void main(String[] args) {

        int first = 10;
        int second = 20;

        System.out.println("BEFORE METHOD CALL");
        System.out.println("First = " + first);
        System.out.println("Second = " + second);

        swap(first, second);

        System.out.println();
        System.out.println("AFTER METHOD CALL");
        System.out.println("First = " + first);
        System.out.println("Second = " + second);
    }
}