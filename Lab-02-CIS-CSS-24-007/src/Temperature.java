
public class Temperature {
    public static void main(String[] args) {

        double celsius = 36.6;

        double fahrenheit1 = celsius * (9 / 5) + 32;
        double fahrenheit2 = celsius * (9.0 / 5) + 32;

        System.out.println("Temperature Conversion");
        System.out.println("----------------------");

        System.out.println("Celsius: " + celsius);
        System.out.println("Using 9/5: " + fahrenheit1);
        System.out.println("Using 9.0/5: " + String.format("%.2f", fahrenheit2));
    }
}
