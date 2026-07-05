package StudentMgmtSystem.student_module.service;


import StudentMgmtSystem.student_module.entity.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> studentList = new ArrayList<>();

    // CREATE
    public void addStudent(Student student) {

//new Student()

        studentList.add(student);
    }

    // READ ALL
    public List<Student> getAllStudents() {
        return studentList;
    }

    // READ ONE (By Name)
    public Student getStudentByName(String name) {
        for (Student s : studentList) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    // UPDATE
    public boolean updateStudent(String oldName, String newName, int newAge, double newMarks) {
        Student s = getStudentByName(oldName);
        if (s != null) {
            s.setName(newName);
            s.setAge(newAge);
            s.setMarks(newMarks);
            return true;
        }
        return false;
    }

    // DELETE
    public boolean deleteStudent(String name) {
        Student s = getStudentByName(name);
        if (s != null) {
            studentList.remove(s);
            return true;
        }
        return false;
    }
}