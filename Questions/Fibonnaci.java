import java.util.Scanner;

public class Fibonnaci {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter the number of series: ");
        int n = obj.nextInt();

        int first = 0, second = 1;

        System.out.println("Fibonacci series: ");

        for (int i = 1; i <= n; i++)
        {
            System.out.println(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }
        
        obj.close();
    }
}