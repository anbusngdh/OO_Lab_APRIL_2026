package WEEk10;

public class Driver {

    public static void main(String[] args) {

        ServiceStudent serviceStudent = new ServiceStudent();

        serviceStudent.addStudent("1", "Sam");
        serviceStudent.addStudent("2", "John");
        //serviceStudent.addStudent("3", "Kelly");

        //System.out.println(serviceStudent.getNoOfStudents());

        serviceStudent.addPayment(serviceStudent.searchStudentById("1"), 100, "Semester 1", "25/6/2025");
        //serviceStudent.addPayment(serviceStudent.searchStudentById("1"), 200, "Semester 2", "25/10/2025");

        System.out.println(serviceStudent.searchStudentById("1").getNo_of_payments());

    }

}
