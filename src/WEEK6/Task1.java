package WEEK6;
import java.util.Scanner;
public class Task1 {

    public static void main(String[] args)
    {



        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer number: ");

        int num = sc.nextInt();  //12345
        reverse(num);  //method/function call

        /*
        while(num > 0) {
            System.out.print((num % 10) + " ");  //5
            num = num / 10;   // 1234
        }
*/

    }
    //copy by value --> num = num
public static void reverse(int n)
{

    while(n > 0) {
        System.out.print((n % 10) + " ");  //5
        n = n / 10;   // 1234
    }


}



}
