package StudentMgmtSystem.student_module.entity;

public class Student {
    private String name;
    private int age;
    private double marks;

    public Student() {
        this.name = "XXXX";
        this.age = 20;
        this.marks = 50.5;
    }

    public Student(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String toString() {
        return "Student [Name=" + name + ", Age=" + age + ", Marks=" + marks + "]";
    }
}