import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String correctUsername = "admin";
        String correctPassword = "12345";

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        if (username.equals(correctUsername) &&
            password.equals(correctPassword)) {

            System.out.println("Access granted");
        } else {
            System.out.println("Access denied");
        }

        input.close();
    }
}
