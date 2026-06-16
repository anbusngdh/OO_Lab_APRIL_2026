package WEEK9;


public class DriverStudent {

    public static void main(String[] args) {


        Student stu1 = new Student();


        stu1.setName("John");
        stu1.setAge(25);
        stu1.setMarks(55.5);

        System.out.println(stu1);

        Student stu2 = new Student("Sam", 30, 80.0);

        System.out.println(stu2);

        Student[] students = new Student[10];  //static array
        students[0] = stu1;
        students[1] = stu2;

        for (int i = 0; i < students.length; i++)
            if (students[i] != null) {
                if (students[i].getMarks() >= 60)
                    System.out.println(students[i].getName() + " you have passed the exam");
                else
                    System.out.println(students[i].getName() + " you have failed the exam");

            }


        //for each loop
        for (Student s : students) {
            if (s != null) {
                if (s.getMarks() >= 60)
                    System.out.println(s.getName() + " you have passed the exam");
                else
                    System.out.println(s.getName() + " you have failed the exam");
            }

        }


    }


}
