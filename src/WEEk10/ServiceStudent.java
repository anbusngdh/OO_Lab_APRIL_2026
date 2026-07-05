package WEEk10;

import java.util.ArrayList;

public class ServiceStudent {


    private ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getStudents() {
        return students;
    }

    //business functions/operations

    //add student
    public void addStudent(String stuid, String name) {
        Student stu1 = new Student(stuid, name);
        students.add(stu1);
        Student.increaseStudentCount();

    }

    //add payment
    public void addPayment(Student s1, int paymentid, String paymentdesc, String paymentdate)
    {
        Payment payment = new Payment(paymentid, paymentdesc, paymentdate);
        s1.getPayments()[s1.getNo_of_payments()] = payment;
        s1.increaseNoOfPayments();
        payment.setStudent(s1);

    }

    //add address
    public void addAddress(Student s1, String street, String state) {
        s1.getAddresses().add(new Address(street, state));
        s1.increaseNoOfAddresses();
    }

    //remove address
    public void removeAddress(Student s1, Address address) {
        s1.getAddresses().remove(address);
        s1.decreaseNoOfAddresses();
    }

    //search student by id
    public Student searchStudentById(String id) {
        for (Student student : students) {
            if(student.getStuId().equals(id))
                return student;
        }

        return null;
    }

    public int getNoOfStudents() {
        return Student.getNo_of_students();
    }

    public int getNoOfPayments(Student student) {
        return student.getNo_of_payments();
    }

    public int getNoOfAddresses(Student student) {
        return student.getNo_of_addresses();
    }
}
