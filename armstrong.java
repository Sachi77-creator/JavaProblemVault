import java.util.Scanner;
class armstrong{
 public static void main(String args[]){
  int n,rev=0,temp,digits=0,original,r;
  Scanner scn=new Scanner(System.in);
  System.out.println("Enter the number:");
  n=scn.nextInt();
  original=n;
  temp=n;
  while(temp!=0)
  {
   temp=temp/10;
   digits++;
  }
  while(n>0)
  {
    r=n%10;
    rev=rev+(int)Math.pow(r,digits);
    n=n/10;
  }
   if(rev==original)
   {
     System.out.println("It is an armstrong number");
   }
   else
   {
     System.out.println("It is not an armstrong number");
   }
  }
}
