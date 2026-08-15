
import java.util.*;
import java.util.regex.Pattern;

public class passwordchecker {
    static void checker(String pass) {
        int count = 0;
        if (pass.length() < 8) {
            System.out.println("password must contain 8 letters");
        } else {
            count++;
        }
        if (Pattern.matches(".*[A-z].*", pass)) {
            count++;
        } else {
            System.out.println("password must contain 1 Uppercase letter");
        }
        if (Pattern.matches(".*[0-9].*", pass)) {
            count++;
        } else {
            System.out.println("password must contain numbers");
        }
        if (Pattern.matches(".*[^a-zA-Z0-9].*", pass)) {
            count++;
        } else {
            System.out.println("Password must contain special character");
        }
        if (count <= 1) {
            System.out.println("Password : Weak");
        }
        if (count > 1 && count <= 3) {
            System.out.println("Password : Medium");
        }
        if (count > 3) {
            System.out.println("Password : Strong");
        }

    }

    public static void main(String[] args) {
        System.out.print("Enter Password : ");
        Scanner s = new Scanner(System.in);
        String password = s.nextLine();

        checker(password);

    }

}