import java.util.Scanner;

public class Matrix {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] matrix = new int[3][3];

        System.out.println("ENTER ELEMENTS OF 3 x 3 MATRIX");
        System.out.println("------------------------------");

        // Read matrix elements
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Enter element [" + i + "][" + j + "]: ");
                matrix[i][j] = input.nextInt();
            }
        }

        // Display matrix
        System.out.println("\nMATRIX");
        System.out.println("------");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }

        // Calculate row sums
        System.out.println("\nROW SUMS");

        for (int i = 0; i < 3; i++) {
            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum += matrix[i][j];
            }

            System.out.println("Row " + (i + 1) + ": " + sum);
        }

        // Calculate column sums
        System.out.println("\nCOLUMN SUMS");

        for (int j = 0; j < 3; j++) {
            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum += matrix[i][j];
            }

            System.out.println("Column " + (j + 1) + ": " + sum);
        }

        // Calculate main diagonal sum
        int diagonalSum = 0;

        for (int i = 0; i < 3; i++) {
            diagonalSum += matrix[i][i];
        }

        System.out.println("\nMain diagonal sum: " + diagonalSum);

        input.close();
    }
}