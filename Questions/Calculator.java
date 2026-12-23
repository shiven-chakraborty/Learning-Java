import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        while (true) 
        {
            System.out.print("Enter the operation (+, -, *, /) or 'e' to exit: ");
            char choice = obj.next().charAt(0);

            if (choice == 'e') 
            {
                System.out.println("Thank you for using the program");
                obj.close();
                return;
            }

            System.out.print("Enter a: ");
            int a = obj.nextInt();
            System.out.print("Enter b: ");
            int b = obj.nextInt();

            switch (choice) 
            {
                case '+' -> System.out.println("The sum of the two numbers is: " + (a + b));
                case '-' -> System.out.println("The difference of the two numbers is: " + (a - b));
                case '*' -> System.out.println("The product of the two numbers is: " + (a * b));
                case '/' -> 
                {
                    if (b == 0) 
                    {
                        System.out.println("Error: Cannot divide by zero");
                    }
                    else 
                    {
                        System.out.println("The quotient of the two numbers is: " + (a / b));
                    }
                }
                default -> System.out.println("Enter a valid operation");
            }
        }
    }
}
