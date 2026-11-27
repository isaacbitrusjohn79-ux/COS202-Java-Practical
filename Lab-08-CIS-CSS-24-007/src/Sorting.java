import java.util.Arrays;

public class Sorting {

    // Bubble Sort
    public static void bubbleSort(int[] a) {

        for (int pass = 0; pass < a.length - 1; pass++) {

            for (int i = 0; i < a.length - 1 - pass; i++) {

                if (a[i] > a[i + 1]) {
                    int temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;
                }
            }
        }
    }

    // Selection Sort
    public static void selectionSort(int[] a) {

        for (int i = 0; i < a.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < a.length; j++) {

                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = a[i];
            a[i] = a[minIndex];
            a[minIndex] = temp;
        }
    }

    public static void main(String[] args) {

        int[][] testData = {
            {1, 2, 3, 4, 5},
            {5, 4, 3, 2, 1},
            {8, 3, 6, 1, 9}
        };

        String[] testNames = {
            "Already sorted",
            "Reversed",
            "Random"
        };

        for (int i = 0; i < testData.length; i++) {

            int[] bubble = Arrays.copyOf(testData[i], testData[i].length);
            int[] selection = Arrays.copyOf(testData[i], testData[i].length);
            int[] builtIn = Arrays.copyOf(testData[i], testData[i].length);

            bubbleSort(bubble);
            selectionSort(selection);
            Arrays.sort(builtIn);

            System.out.println("\n" + testNames[i] + " data");
            System.out.println("Original:        " + Arrays.toString(testData[i]));
            System.out.println("Bubble Sort:     " + Arrays.toString(bubble));
            System.out.println("Selection Sort:  " + Arrays.toString(selection));
            System.out.println("Arrays.sort():   " + Arrays.toString(builtIn));
        }
    }
}