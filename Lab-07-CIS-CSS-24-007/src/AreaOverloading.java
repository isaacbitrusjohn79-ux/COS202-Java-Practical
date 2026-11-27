public class AreaOverloading {

    // Area of a square
    public static double area(double side) {
        return side * side;
    }

    // Area of a rectangle
    public static double area(double length, double width) {
        return length * width;
    }

    // Area of a circle
    public static double area(double radius, boolean isCircle) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {

        System.out.println("METHOD OVERLOADING");
        System.out.println("------------------");

        System.out.println("Area of square: "
                + area(5));

        System.out.println("Area of rectangle: "
                + area(10, 4));

        System.out.printf("Area of circle: %.2f%n",
                area(7, true));
    }
}