package StudentMgmtSystem.AppModule;


import StudentMgmtSystem.student_module.controller.StudentController;
import StudentMgmtSystem.student_module.service.StudentService;
import StudentMgmtSystem.student_module.view.StudentView;

public class MainApp {
    public static void main(String[] args) {
        // Initialize MVC components
        StudentService service = new StudentService();
        StudentView view = new StudentView();

        // Pass service and view components into the controller
        StudentController controller = new StudentController(service, view);

        // Start the application
        controller.run();
    }
}