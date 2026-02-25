import java.util.*;
interface Account
{
   void deposit(double amount);
   void withdraw(double amount);
   static void displayPolicy()
   {
     System.out.println("--------------------------------------------------BANK POLICY---------------------------------------------------------");
     System.out.println("1.SavingsAccount:Withdrawal is possible only if balance is greater than 1000 and withdrawal amount is less than 15000");
     System.out.println("2.CurrentAccount:Withdrawal is possible only if overdraft amount is less than 50000");
     System.out.println("-----------------------------------------------------------------------------------------------------------------------\n");
   }
}
class Savings implements Account
{
    double b=0.0;
    Savings(double initial)
    {
       this.b=initial;
    } 
    public void deposit(double amount)
    {
      if(amount>0)
      {
        double bal=amount;
        b=b+bal;
        System.out.println("Rs "+bal+" deposited successfully");
      }
      else
      {
        System.out.println("Invalid!deposit Amount");
      }
     }
     public void withdraw(double amount)
     {
      if(b>=1000 && amount<=15000 && b>=amount)
      {
          b-=amount;
          System.out.println("Rs " +amount+" withdrawn successfully");
          System.out.println("--------SAVINGS ACCOUNT BALANCE---------");
          System.out.println("The balance after withdrawn is:"+b);
          System.out.println();
      }
      else
      {
          System.out.println("The Balance is less or withdrawn amount is greater than the balance for the savings account");
      }
     }
}
class Current implements Account
{
     double b1=0.0;
     Current(double init)
     {
       this.b1=init;
     }
     public void deposit(double amount)
     {
        if(amount>0)
        {
           double d=amount;
           b1=b1+d;
           System.out.println("Rs "+d+" deposited successfully");
         }
         else
         {
             System.out.println("Invalid!deposit Amount");
         }
      }
      public void withdraw(double amount)
      {
         if(b1>=1000 && amount<=50000 && b1>=amount)
         { 
            b1-=amount;
            System.out.println("Rs "+amount+" withdrawn successfully");
            System.out.println("--------CURRENT ACCOUNT BALANCE---------");
            System.out.println("The balance after withdrawn is:"+b1);
         }
         else
         {
          System.out.println("The Balance is less or withdrawn amount is greater than the balance for the current account");
         }
       }
}
class Bank
{
   public static void main(String args[])
   {
       Account.displayPolicy();
       double si,ci,dep_sav,with_sav,dep_cur,with_cur;
       Scanner scn=new Scanner(System.in);
       System.out.println("Enter the initial balance for the Savings Account:");
       si=scn.nextDouble();
       System.out.println("Enter the initial balance for the Current Account:");
       ci=scn.nextDouble();
       System.out.println("Enter the deposit amount for the Savings Account:");
       dep_sav=scn.nextDouble();
       System.out.println("Enter the deposit amount for the Current Account:");
       dep_cur=scn.nextDouble();
       System.out.println("Enter the withdrawal amount for the Savings Account:");
       with_sav=scn.nextDouble();
       System.out.println("Enter the withdrawal amount for the Current Account:");
       with_cur=scn.nextDouble();
       Savings sa=new Savings(si);
       sa.deposit(dep_sav);
       sa.withdraw(with_sav);
       Current ca=new Current(ci);
       ca.deposit(dep_cur);
       ca.withdraw(with_cur);
    }
}