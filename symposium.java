import java.util.*;
public class symposium
{
  public static void main(String args[])
  {
      Scanner scn=new Scanner(System.in);
      int m,n,i;
      System.out.print("Enter the no.of students registered for online quiz:");
      m=scn.nextInt();
      System.out.print("Enter the no.of students registered for paper presentation:");
      n=scn.nextInt();
      scn.nextLine();
      String[] on=new String[m];
      String[] pap=new String[n];
      System.out.println("Enter the names of students registered for online quiz:");
      for(i=0;i<m;i++)
      {
        on[i]=scn.nextLine();
      }
      System.out.println("Enter the names of students registered for paper presentation:");
      for(i=0;i<n;i++)
      {
        pap[i]=scn.nextLine();
      }
      System.out.println("The list of students registered for online quiz:");
      for(i=0;i<m;i++)
      {
          System.out.println(on[i]);
      }
      System.out.println("===========================");
      System.out.println("The list of students registered for paper presentation:");
      for(i=0;i<n;i++)
      {
          System.out.println(pap[i]);
      }
      System.out.println("===========================");
  }
}