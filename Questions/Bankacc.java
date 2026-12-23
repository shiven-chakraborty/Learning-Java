import java.util.Scanner;

public class Bankacc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int savedAcc = 12345;
        int balance = 10000;

        System.out.print("Enter account number: ");
        int acc = sc.nextInt();

        if (acc != savedAcc) 
        {
            System.out.println("Invalid account number");
        } 
        else 
        {
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 ->                     
                {
                        System.out.print("Enter amount: ");
                        int amt = sc.nextInt();
                        balance = balance + amt;
                        System.out.println("Balance: " + balance);
                }
                case 2 ->                     
                {
                        System.out.print("Enter amount: ");
                        int amt = sc.nextInt();
                        if (amt > balance)
                        {
                            System.out.println("Error: Insufficient balance");
                        }
                        else
                        {
                            balance = balance - amt;
                            System.out.println("Balance: " + balance);
                        }                          
                }
                default -> System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}
