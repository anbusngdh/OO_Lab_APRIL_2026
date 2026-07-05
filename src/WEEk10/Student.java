package WEEk10;

import java.util.ArrayList;

public class Student {

    //core/basic instance variables

    private String stuId;
    private String stuName;

    //binding - instance variables
    //static array --> student --> payment
    private Payment[] payments = new Payment[10];

    //student --> address
    private ArrayList<Address> addresses = new ArrayList<Address>();

    //other variables --> to keep track
    private static int no_of_students; //sharing
    private int no_of_payments;
    private int no_of_addresses;

    //methods
    public static void increaseStudentCount() {
        no_of_students++;
    }

    public static void decreaseStudentCount() {

        no_of_students--;
    }

    public void increaseNoOfPayments() {
        no_of_payments++;
    }

    public void decreaseNoOfPayments() {
        no_of_payments--;
    }

    public void increaseNoOfAddresses() {
        no_of_addresses++;
    }
    public void decreaseNoOfAddresses() {
        no_of_addresses--;
    }

    public Student() {
    }

    public Student(String stuId, String stuName) {
        this.stuId = stuId;
        this.stuName = stuName;
    }

    public String getStuId() {
        return stuId;
    }

    public void setStuId(String stuId) {
        this.stuId = stuId;
    }

    public String getStuName() {
        return stuName;
    }

    public void setStuName(String stuName) {
        this.stuName = stuName;
    }

    public Payment[] getPayments() {
        return payments;
    }

    public ArrayList<Address> getAddresses() {
        return addresses;
    }

    public static int getNo_of_students() {
        return no_of_students;
    }

    public int getNo_of_payments() {
        return no_of_payments;
    }

    public int getNo_of_addresses() {
        return no_of_addresses;
    }

    @Override
    public String toString() {
        return "Student{" +
                "stuId='" + stuId + '\'' +
                ", stuName='" + stuName + '\'' +
                '}';
    }
}
