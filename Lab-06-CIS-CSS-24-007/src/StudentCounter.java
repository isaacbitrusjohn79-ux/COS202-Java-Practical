public class StudentCounter {
    public static void main(String[] args) {

        Student student1 = new Student("Isaac", "CIS/001", 85);
        Student student2 = new Student("John", "CIS/002", 78);
        Student student3 = new Student("Peter", "CIS/003", 90);
        Student student4 = new Student("Mark", "CIS/004", 67);
        Student student5 = new Student("Luke", "CIS/005", 82);

        System.out.println("STUDENT OBJECT COUNTER");
        System.out.println("----------------------");

        System.out.println("Total students created: "
                + Student.getStudentCount());
    }
}