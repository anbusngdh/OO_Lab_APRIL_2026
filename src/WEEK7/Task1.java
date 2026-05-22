package WEEK7;
import java.util.Scanner;
public class Task1 {

    public static void main(String[] args)
    {
        final int SIZE = 16;
        Scanner input = new Scanner(System.in);

        //int num[] = new int[16];
        int[] num = new int[SIZE];

        System.out.println("Enter array elements: ");
        //populate array
        for(int i = 0; i < SIZE; i++)
            num[i] = input.nextInt();

        //method call
        determineOddEven(num);

        //read array
        //for(int i = 0; i < SIZE; i++)
        //    System.out.print(num[i] + " ");

        /*
        int odd, even;
        odd = even = 0;
        //process - determine number --> odd /even
        for(int i = 0; i < SIZE; i++)
            if(num[i] % 2 == 0)
                even = even + 1;
            else
                odd = odd + 1;

        System.out.println("Total odd numbers: " + odd);
        System.out.println("Total even numbers: " + even);
        */
    }

    public static void determineOddEven(int[] arr)
    {

        int odd, even;
        odd = even = 0;
        //process - determine number --> odd /even
       // for(int i = 0; i < arr.length; i++)  //index out of bound exception
        //    if(arr[i] % 2 == 0)
         //       even = even + 1;
         //   else
         //       odd = odd + 1;
            //for each loop
        for(int i: arr)
        {
            if(i % 2 == 0)
                even = even + 1;
            else
                odd = odd + 1;
        }

        System.out.println("Total odd numbers: " + odd);
        System.out.println("Total even numbers: " + even);

    }


}
