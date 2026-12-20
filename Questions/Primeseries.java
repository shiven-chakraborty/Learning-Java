import java.util.Scanner;

public class Primeseries {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter the number of terms: ");
        int n = obj.nextInt();

         for (int count = 0, num = 2; count < n; num++) 
        {
            int i;
            for (i = 2; i < num; i++) 
            {
                if (num % i == 0) break;
            }
            
            if (i == num) 
            {
                System.out.print(num + " ");
                count++;
            }
        }

        obj.close();
    }
}