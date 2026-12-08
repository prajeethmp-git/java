
import java.util.Scanner;

public class EmailOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your email address: ");
        String email = sc.nextLine();

        System.out.println("\n1. Length of email: " + email.length());

        String trimmedEmail = email.trim();

        System.out.println("9. Trimmed email: " + trimmedEmail);

        int pos = trimmedEmail.indexOf('@');

        if (pos == -1 || pos == 0 ||
            pos == trimmedEmail.length() - 1) {

            System.out.println("Invalid email format.");
        }
        else {

            String username = trimmedEmail.substring(0, pos);

            System.out.println("2. Username: " + username);

            String domain = trimmedEmail.substring(pos + 1);

            System.out.println("3. Domain: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("Belongs to BMSCE.");
            }
            else {
                System.out.println("Does not belong to BMSCE.");
            }

            String lowerEmail = trimmedEmail.toLowerCase();

            System.out.println("4. Lowercase email: " + lowerEmail);

            System.out.print("\nEnter prefix to check: ");
            String prefix = sc.nextLine();

            if (trimmedEmail.startsWith(prefix)) {
                System.out.println("5. Email starts with the given prefix.");
            }
            else {
                System.out.println("5. Email does not start with the given prefix.");
            }

            if (lowerEmail.endsWith("bmsce.ac.in")) {
                System.out.println("6. Email ends with valid domain.");
            }
            else {
                System.out.println("6. Email does not end with valid domain.");
            }

            String newEmail = lowerEmail.replace(
                "bmsce.ac.in", "cse.bmsce.ac.in");

            System.out.println("7. Updated email: " + newEmail);

            System.out.print("\nEnter sequence to search: ");
            String sequence = sc.nextLine();

            if (lowerEmail.contains(sequence.toLowerCase())) {
                System.out.println("8. Email contains the given sequence.");
            }
            else {
                System.out.println("8. Email does not contain the given sequence.");
            }
        }

        System.out.print("\nEnter another email address: ");
        String email2 = sc.nextLine();

        if (trimmedEmail.equalsIgnoreCase(email2.trim())) {
            System.out.println("10. Both email addresses are identical.");
        }
        else {
            System.out.println("10. Both email addresses are different.");
        }

        sc.close();
    }
}
