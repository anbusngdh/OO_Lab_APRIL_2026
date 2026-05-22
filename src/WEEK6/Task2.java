package WEEK6;
import java.util.Scanner;
public class Task2 {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 3 integer numbers: ");

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();


        displaySortedNumbers(num1,num2,num3);
        /*
        //finding largest number
        int largest = 0;
        if(num1 > num2 && num1 > num3)
            largest = num1;
        else if(num2 > num1 && num2 > num3)
            largest = num2;
        else
            largest = num3;

        //finding smallest number
        int smallest = 0;
        if(num1 < num2 && num1 < num3)
            smallest = num1;
        else if(num2 < num1 && num2 < num3)
            smallest = num2;
        else
            smallest = num3;

        int s_largest = 0;
        if(num1 > smallest && num1 < largest)
            s_largest = num1;
        else if(num2 > smallest && num2 < largest)
            s_largest = num2;
        else
            s_largest = num3;
        System.out.println(largest + " " + s_largest + " " + smallest);
*/

    }


    public static void displaySortedNumbers(int num1, int num2, int num3)
    {

        //finding largest number
        int largest = 0;
        if(num1 > num2 && num1 > num3)
            largest = num1;
        else if(num2 > num1 && num2 > num3)
            largest = num2;
        else
            largest = num3;

        //finding smallest number
        int smallest = 0;
        if(num1 < num2 && num1 < num3)
            smallest = num1;
        else if(num2 < num1 && num2 < num3)
            smallest = num2;
        else
            smallest = num3;

        int s_largest = 0;
        if(num1 > smallest && num1 < largest)
            s_largest = num1;
        else if(num2 > smallest && num2 < largest)
            s_largest = num2;
        else
            s_largest = num3;
        System.out.println(largest + " " + s_largest + " " + smallest);

    }



}
