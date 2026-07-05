package StudentMgmtSystem.student_module.controller;

import StudentMgmtSystem.student_module.entity.InternationalStudent;
import StudentMgmtSystem.student_module.entity.Student;
import StudentMgmtSystem.student_module.service.StudentService;
import StudentMgmtSystem.student_module.view.StudentView;


import java.util.List;

public class StudentController {
    private StudentService service;
    private StudentView view;

    public StudentController(StudentService service, StudentView view) {

        this.service = service;
        this.view = view;
    }

    public void run() {
        int choice;
        do {
            // The controller safely delegates the UI display to the view layer
            choice = view.showMenu();
            switch (choice) {
                case 1:
                    Student regular = view.promptForStudentInput();
                    service.addStudent(regular);
                    view.displayMessage("Regular student added successfully!");
                    break;
                case 2:
                    InternationalStudent inter = view.promptForInternationalStudentInput();
                    service.addStudent(inter);
                    view.displayMessage("International student added successfully!");
                    break;
                case 3:
                    List<Student> list = service.getAllStudents();
                    view.displayStudents(list);
                    break;
                case 4:
                    String oldName = view.promptForName("Enter the name of the student to update: ");
                    Student existing = service.getStudentByName(oldName);
                    if (existing != null) {
                        System.out.println("Enter new details:");
                        Student updatedData = view.promptForStudentInput();
                        service.updateStudent(oldName, updatedData.getName(), updatedData.getAge(), updatedData.getMarks());
                        view.displayMessage("Student updated successfully!");
                    } else {
                        view.displayMessage("Student not found.");
                    }
                    break;
                case 5:
                    String nameToDelete = view.promptForName("Enter the name of the student to delete: ");
                    if (service.deleteStudent(nameToDelete)) {
                        view.displayMessage("Student deleted successfully!");
                    } else {
                        view.displayMessage("Student not found.");
                    }
                    break;
                case 6:
                    view.displayMessage("Exiting system. Goodbye!");
                    break;
                default:
                    view.displayMessage("Invalid choice. Please enter a option between 1 and 6.");
            }
        } while (choice != 6);
    }
}