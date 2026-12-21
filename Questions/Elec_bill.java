import java.util.Scanner;

public class Elec_bill {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = obj.nextLine(); 
        
        System.out.println("Enter your bill number: ");
        int billno = obj.nextInt(); 

        System.out.println("Enter your units used: ");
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
        

        System.out.println("For accessing your electricity bill, enter your bill number: ");
        int check = obj.nextInt();
        if (check == billno)
        {
            System.out.println("\nUser verified....\nName: " + name + "\nBill number: " + billno + "\nBill amount: " + bill);
        }


        
        obj.close();
    }
}