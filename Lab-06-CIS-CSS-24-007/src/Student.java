
public class Student {
    private String name;
    private String matricNumber;
    private double score;

    // Static counter shared by all Student objects
    private static int studentCount = 0;

    public Student(String name, String matricNumber, double score) {
        this.name = name;
        this.matricNumber = matricNumber;
        setScore(score);

        // Count each object created
        studentCount++;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Invalid name!");
        }
    }

    public void setMatricNumber(String matricNumber) {
        if (matricNumber != null && !matricNumber.trim().isEmpty()) {
            this.matricNumber = matricNumber;
        } else {
            System.out.println("Invalid matric number!");
        }
    }

    public void setScore(double score) {
        if (score >= 0 && score <= 100) {
            this.score = score;
        } else {
            System.out.println("Invalid score! Score must be between 0 and 100.");
        }
    }

    // Return the total number of Student objects created
    public static int getStudentCount() {
        return studentCount;
    }
public double getScore() {
    return score;
}
    public String toString() {
        return "Name: " + name
                + "\nMatric Number: " + matricNumber
                + "\nScore: " + score;
    }
}
