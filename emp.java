import java.util.Scanner;
public class ATM
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        float balance = 0f;
        int option;
        boolean running = true;
        while (running) 
        {
            System.out.println("\n====== ATM MENU ======");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your option: ");
            option = scn.nextInt();
            switch (option) 
            {
                case 1:
                    System.out.println("Current Balance: Rs." + balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: Rs.");
                    int deposit = scn.nextInt();
                    if (deposit > 0)
                    {
                        balance += deposit;
                        System.out.println("Rs." + deposit + " deposited successfully.");
                    } else 
                    {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: Rs.");
                    int withdraw = scn.nextInt();
                    if (withdraw > 0 && withdraw <= balance) 
                    {
                        balance -= withdraw;
                        System.out.println("Rs." + withdraw + " withdrawn successfully.");
                    } else 
                    {
                        System.out.println("Insufficient balance or invalid amount.");
                    }
                    break;
                case 4:
                    System.out.println("Exiting ATM. Thank you!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scn.close();
    }
}
