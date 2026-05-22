package WEEK2;
import java.util.Scanner;
public class Task2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number between 0 and 1000");

        short number = sc.nextShort();  //245

        short second_digit, third_digit;
        third_digit = (short)(number % 10);  //245 ---> 5
        number = (short)(number /10);  //245 ---> 24
        second_digit = (short)(number % 10);  //24 ---> 4

        number = (short)(number / 10);// 24 ---> 2

        System.out.println("The total multiplication is: " + (number*second_digit*third_digit));

    }

}
