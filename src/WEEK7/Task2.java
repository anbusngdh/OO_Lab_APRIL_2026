package WEEK7;
import java.util.Scanner;
public class Task2 {


    public static void main(String[] args) {

        final int ROW = 2;
        final int COL = 2;
        Scanner input = new Scanner(System.in);

        double[][] matrix1 = new double[ROW][COL];
        double[][] matrix2 = new double[ROW][COL];
        double[][] matrix3 = new double[ROW][COL];


        int[][] x = {
                {1,2,3},
                {1,2}
        };

        System.out.println("Enter the values in the matrix1: ");
        //populate array
        //matrix1.length ?  matrix1[i].length ?
        for (int i = 0; i < matrix1.length; i++)
            for(int j = 0; j < matrix1[0].length; j++)
                matrix1[i][j] = input.nextDouble();


        System.out.println("Enter the values in the matrix2: ");
        //populate array
        //matrix1.length ?  matrix1[i].length ?
        for (int i = 0; i < matrix1.length; i++)
            for(int j = 0; j < matrix2[1].length; j++)
                matrix2[i][j] = input.nextDouble();

        //add
        for (int i = 0; i < matrix3.length; i++)
            for(int j = 0; j < matrix3[1].length; j++)
                matrix3[i][j] = matrix1[i][j] + matrix2[i][j];
        //display
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[0].length; j++)
                System.out.print(matrix3[i][j] + " ");
            System.out.println();
        }

    }


}
