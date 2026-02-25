import java.util.*;
class palindrome{
 public static void main(String args[]){
 int r,n;
 System.out.println("Enter n:");
 Scanner scn=new Scanner(System.in);
 n=scn.nextInt();
 int rev=0,temp;
 temp=n;
 while(temp>0)
 {
  r=temp%10;
  rev=rev*10+r;
  temp=temp/10;
 }
 if(n==rev)
    System.out.println("It is palindrome");
 else
     System.out.println("Not palindrome");
 }
}