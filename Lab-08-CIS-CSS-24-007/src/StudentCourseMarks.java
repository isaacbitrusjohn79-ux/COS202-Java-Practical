
public class StudentCourseMarks {
    public static void main(String[] args) {
        int[][] marks = {
            {80, 75, 90, 85},
            {65, 70, 60, 75},
            {90, 85, 95, 80},
            {55, 60, 65, 70},
            {75, 80, 85, 90}
        };

        System.out.println("STUDENT COURSE MARKS");
        System.out.println("--------------------");

        for (int i = 0; i < marks.length; i++) {
            int total = 0;

            for (int j = 0; j < marks[i].length; j++) {
                total += marks[i][j];
            }

            double average = (double) total / marks[i].length;

            System.out.println("Student " + (i + 1));
            System.out.println("Total: " + total);
            System.out.printf("Average: %.2f%n%n", average);
        }

        System.out.println("COURSE AVERAGES");
        System.out.println("---------------");

        for (int j = 0; j < marks[0].length; j++) {
            int total = 0;

            for (int i = 0; i < marks.length; i++) {
                total += marks[i][j];
            }

            double average = (double) total / marks.length;

            System.out.printf("Course %d: %.2f%n", j + 1, average);
        }
    }
}
