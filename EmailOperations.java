
import java.util.Scanner;

public class EmailOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your email address: ");
        String email = sc.nextLine();

        System.out.println("Length of email: " + email.length());

        int at = email.indexOf('@');
        String username = email.substring(0, at);
        System.out.println("Username: " + username);

        String domain = email.substring(at + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in")) {
            System.out.println("Belongs to BMSCE institution.");
        } else {
            System.out.println("Does not belong to BMSCE institution.");
        }

        String lowerEmail = email.toLowerCase();
        System.out.println("Lowercase email: " + lowerEmail);

        System.out.print("Enter prefix (registration number): ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix)) {
            System.out.println("Email starts with the given prefix.");
        } else {
            System.out.println("Email does not start with the given prefix.");
        }

        if (email.endsWith("bmsce.ac.in")) {
            System.out.println("Email ends with valid BMSCE domain.");
        } else {
            System.out.println("Email does not end with valid BMSCE domain.");
        }

        String updatedEmail = email.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in"
        );
        System.out.println("Updated email: " + updatedEmail);

        System.out.print("Enter character or sequence to search: ");
        String search = sc.nextLine();

        if (email.contains(search)) {
            System.out.println("Email contains " + search);
        } else {
            System.out.println("Email does not contain " + search);
        }

        String trimmedEmail = email.trim();
        System.out.println("Trimmed email: " + trimmedEmail);

        System.out.print("Enter another email address: ");
        String email2 = sc.nextLine();

        if (email.equalsIgnoreCase(email2)) {
            System.out.println("Both email addresses are identical.");
        } else {
            System.out.println("Both email addresses are different.");
        }

        sc.close();
    }
}
