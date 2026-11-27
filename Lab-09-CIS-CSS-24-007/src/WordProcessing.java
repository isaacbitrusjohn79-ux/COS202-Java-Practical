
import java.util.Scanner;

public class WordProcessing {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("Number of words: 0");
            System.out.println("No words entered.");
        } else {
            String[] words = sentence.split("\\s+");

            String longestWord = words[0];

            for (String word : words) {
                if (word.length() > longestWord.length()) {
                    longestWord = word;
                }
            }

            System.out.println("\nWORD ANALYSIS");
            System.out.println("-------------");
            System.out.println("Number of words: " + words.length);
            System.out.println("Longest word: " + longestWord);

            System.out.println("\nEACH WORD");
            for (String word : words) {
                System.out.println(word);
            }
        }

        input.close();
    }
}
