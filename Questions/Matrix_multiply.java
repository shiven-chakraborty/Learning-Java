import java.util.Scanner;

public class Matrix_multiply {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        int[][] m1 = new int[3][3];
        int[][] m2 = new int[3][3];



        //Inputting the value of m1
        for (int i = 0; i <= 2; i++)
        {
            for (int j = 0; j <= 2; j++)
            {
                System.out.println("Enter the value of " + (i + 1) + " x " + (j + 1) + " box of m1: ");
                m1[i][j] = obj.nextInt();
            }
        }
        System.out.println();
    
        //Inputting the value of m2
        for (int i = 0; i <= 2; i++)
        {
            for (int j = 0; j <= 2; j++)
            {
                System.out.println("Enter the value of " + (i + 1) + " x " + (j + 1) + " box of m2: ");
                m2[i][j] = obj.nextInt();
            }
        }
        System.out.println();


        //Multiplication logic
        int[][] m3 = new int[3][3];

        for (int i = 0; i <= 2; i++)
        {
            for (int j = 0; j <= 2; j++)
            {
                m3[i][j] = 0;
                for (int k = 0; k <= 2; k++)
                {
                    m3[i][j] += m1[i][k] * m2[k][j];
                }
            }
        }

        //Printing m3
        for (int i = 0; i <= 2; i++)
        {
            for (int j = 0; j <= 2; j++)
            {
                System.out.print(" " + m3[i][j]);
            }
            System.out.println();
        }



        
        obj.close();
    }
}
