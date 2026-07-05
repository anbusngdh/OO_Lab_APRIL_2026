package StudentMgmtSystem.student_module.view;

import StudentMgmtSystem.student_module.entity.InternationalStudent;
import StudentMgmtSystem.student_module.entity.Student;
import StudentMgmtSystem.student_module.utilities.MenuComponent;

import java.util.List;
import java.util.Scanner;

public class StudentView {
    private Scanner scanner = new Scanner(System.in);
    // Aggregate the new menu component
    private MenuComponent menu = new MenuComponent();

    // Forward the menu logic to the MenuComponent
    public int showMenu() {
        return menu.displayAndGetChoice();
    }

    public Student promptForStudentInput() {
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();
        return new Student(name, age, marks);
    }

    public InternationalStudent promptForInternationalStudentInput() {
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter Country of Origin: ");
        String country = scanner.nextLine();
        return new InternationalStudent(name, age, marks, country);
    }

    public String promptForName(String message) {
        scanner.nextLine(); // Clear buffer
        System.out.print(message);
        return scanner.nextLine();
    }

    public void displayStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println(s.toString());
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}