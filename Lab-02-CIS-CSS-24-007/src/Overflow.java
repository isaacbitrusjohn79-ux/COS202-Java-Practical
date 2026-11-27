
public class Overflow {
    public static void main(String[] args) {

        int maxInt = Integer.MAX_VALUE;

        System.out.println("INTEGER OVERFLOW");
        System.out.println("----------------");

        System.out.println("Maximum int value: " + maxInt);
        System.out.println("Maximum int + 1: " + (maxInt + 1));

        long maxLong = (long) Integer.MAX_VALUE + 1;

        System.out.println("Using long: " + maxLong);
    }
}
