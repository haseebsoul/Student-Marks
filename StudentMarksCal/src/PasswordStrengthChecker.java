import java.util.Scanner;

public class PasswordStrengthChecker {
    public static void checkPassword(String password) {
        if (password.length() < 6) {
            System.out.println("Too Short");
        }
        else if (password.length() <= 10) {
            if (password.matches("[a-zA-Z]+") || password.matches("[0-9]+")) {
                System.out.println("Weak");
            } else if (password.matches(".*[a-zA-Z].*") && password.matches(".*[0-9].*")) {
                System.out.println("Medium");
            } else {
                System.out.println("Weak");
            }
        }
        else {
            if (password.matches(".*[a-zA-Z].*") && password.matches(".*[0-9].*") && password.matches(".*[!@#$%^&*].*")) {
                System.out.println("Strong");
            } else {
                System.out.println("Medium");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a password: ");
        String password = sc.nextLine();

        checkPassword(password);
    }
}
