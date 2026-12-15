import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String p = sc.nextLine();

        boolean upper = p.matches(".*[A-Z].*");
        boolean lower = p.matches(".*[a-z].*");
        boolean digit = p.matches(".*[0-9].*");
        boolean special = p.matches(".*[@#$%^&+=!].*");
        boolean length = p.length() >= 8;

        if (upper && lower && digit && special && length) {
            System.out.println("Strong Password");
        } else {
            System.out.println("Wrong Password");
        }
    }
}
