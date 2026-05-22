package WEEK5;
import java.util.Scanner;
public class Task2 {


    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);
        int step = 0;
        System.out.print("Please enter the desired step: ");
        while((step = sc.nextInt()) != -1) {
            System.out.println("Celsius\t\t\tFahrenheit");

            //counter controlled loop -> control variable, conditional expression, increment/
            //decrement operators
            int i = 0;  //control variable
            //post condition
            //  for(; i <= 100; ){
            //   while(i <= 100)   // conditional expression
            do {

                System.out.printf("%d\t\t\t\t%.1f", i, (i * 9 / 5.0) + 32);
                System.out.println();
                i = i + step;  // i+=2
            } while (i <= 100);

            System.out.print("Please enter the desired step: ");
        }

    }


}
