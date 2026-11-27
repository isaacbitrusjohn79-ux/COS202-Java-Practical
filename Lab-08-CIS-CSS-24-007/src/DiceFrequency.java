import java.util.Random;

public class DiceFrequency {

    public static void main(String[] args) {

        Random random = new Random();

        int[] frequency = new int[7];

        // Generate 60 dice throws
        for (int i = 1; i <= 60; i++) {

            int dice = random.nextInt(6) + 1;

            frequency[dice]++;
        }

        System.out.println("DICE THROW FREQUENCY");
        System.out.println("--------------------");

        int total = 0;

        for (int face = 1; face <= 6; face++) {

            System.out.println("Face " + face + ": "
                    + frequency[face] + " times");

            total += frequency[face];
        }

        System.out.println("--------------------");
        System.out.println("Total throws: " + total);
    }
}