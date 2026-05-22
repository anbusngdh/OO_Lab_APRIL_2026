package WEEK5;

import java.util.Scanner;

public class Task1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your score or enter -1 to end the program: ");

        //int score = sc.nextInt();
        int score = -1;  //sentinel controlled loop - control variable, conditional expression
        while((score = sc.nextInt()) != -1) {  //pre condition
            if (score >= 60 && score <= 100)
                System.out.println("You pass the exam");
            else if (score >= 0 && score < 60)
                System.out.println("You fail the exam");

            System.out.print("Enter your score or enter -1 to end the program: ");

          //  score = sc.nextInt();

        }


    }


}
