package StudentMgmtSystem.student_module.utilities;
import java.util.Scanner;
public class MenuComponent {
    private Scanner scanner = new Scanner(System.in);

    // Displays the menu options and returns the validated user choice
    public int displayAndGetChoice() {
        System.out.println("\n===== STUDENT CRUD SYSTEM =====");
        System.out.println("1. Add Regular Student");
        System.out.println("2. Add International Student");
        System.out.println("3. Display All Students");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");

        // Simple validation to handle non-integer inputs safely
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number between 1 and 6.");
            System.out.print("Enter choice: ");
            scanner.next(); // Clear invalid input
        }

        return scanner.nextInt();
    }
}