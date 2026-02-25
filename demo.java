import java.util.Scanner;
public class demo{
  static int step(int s){
    if(s==0 || s==1)
       return 1;
    else
       return step(s-1)+step(s-2);
  }
  public static void main(String args[]){
    Scanner scn=new Scanner(System.in);
    System.out.println("Enter steps:");
    int a=scn.nextInt();
    int s=step(a);
    System.out.println("No. of ways:"+s);
   }
}
