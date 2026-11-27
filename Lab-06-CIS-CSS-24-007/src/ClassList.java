
public class ClassList {
    public static void main(String[] args) {

        Student[] students = {
            new Student("Isaac", "CIS/001", 85),
            new Student("John", "CIS/002", 78),
            new Student("Peter", "CIS/003", 90),
            new Student("Mark", "CIS/004", 67),
            new Student("Luke", "CIS/005", 82),
            new Student("David", "CIS/006", 74),
            new Student("James", "CIS/007", 88),
            new Student("Paul", "CIS/008", 69),
            new Student("Daniel", "CIS/009", 95),
            new Student("Samuel", "CIS/010", 80)
        };

        double total = 0;
        Student highest = students[0];

        for (Student student : students) {
            total += student.getScore();

            if (student.getScore() > highest.getScore()) {
                highest = student;
            }
        }

        double average = total / students.length;

        System.out.println("CLASS LIST ANALYSIS");
        System.out.println("-------------------");
        System.out.println("Number of students: " + students.length);

        System.out.println("\nSTUDENT WITH HIGHEST SCORE");
        System.out.println(highest);

        System.out.println("\nCLASS AVERAGE: " + average);
    }
}
