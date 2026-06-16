package WEEK9;

//entity/domain class   -> store data
public class Student {

    //instance variables  -> features, encapsulation --> protection
    private String name;
    private int age;
    private double marks;

    //behaviours --> methods

    //constructor  --> explicit vs implicit
    public Student() {  //default

        this.name = "XXXX";
        this.age = 20;
        this.marks = 50.5;
    }

    //parameterized
    public Student(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    //getters and setters
    //name
    //getter  --> name
    public String getName() {
        return name;
    }
    //setter - name
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public double getMarks() {
        return marks;
    }
    public void setMarks(double marks) {
        this.marks = marks;
    }
    //display the content of the object
    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + ", marks=" + marks + "]";
    }




}
