
public class StudentTest {
    public static void main(String[] args) {

        Student student1 = new Student("Isaac", "CIS/CSS/24/007", 85);
        Student student2 = new Student("John", "CIS/CSS/24/008", 78);
        Student student3 = new Student("Peter", "CIS/CSS/24/009", 90);
        Student student4 = new Student("Mark", "CIS/CSS/24/010", 67);
        Student student5 = new Student("Luke", "CIS/CSS/24/011", 82);

        System.out.println("STUDENT RECORDS");
        System.out.println("================");

        System.out.println(student1);
        System.out.println("----------------");
        System.out.println(student2);
        System.out.println("----------------");
        System.out.println(student3);
        System.out.println("----------------");
        System.out.println(student4);
        System.out.println("----------------");
        System.out.println(student5);
    }
}
