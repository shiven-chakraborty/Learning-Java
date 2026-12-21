import java.util.Scanner;

public class Elec_bill 
{
    public static void main(String[] args) 
    {
        Scanner obj = new Scanner(System.in);

        String name = "Shiven"; 
        int billno = 409;
        
        System.out.println("For accessing your electricity bill, enter your bill number: ");
        int check = obj.nextInt();
        if (check == billno)
        {
            System.out.println("\nUser verified.... Enter your units used: ");
            int units = obj.nextInt(); 

            int bill = 0;

            if (units <= 100) 
            {
                bill = units * 2;
            } 

            else if (units <= 200)
            {
                bill = (100 * 2) + (units - 100) * 3;
            } 

            else if (units <= 300) 
            {
                bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
            } 

            else 
            {
                bill = (100 * 2) + (100 * 3) + (100 * 5) + (units - 300) * 6;
            }

        
            System.out.println("\nName: " + name + "\nBill number: " + billno + "\nBill amount: " + bill);
        }

        else
        {
            System.out.println("Invalid Bill Number!");
        }


        
        obj.close();
    }
}