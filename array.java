import java.util.*;
public class array
{
  public static void main(String args[]){
  int a[]=new int[5];
  int b[]=new int[5];
  int c[]=new int[Math.min(a.length,b.length)];
  Scanner scn=new Scanner(System.in);
  int i,j,k=0;
  System.out.println("Enter the first array elements:");
  for(i=0;i<5;i++)
  {
      a[i]=scn.nextInt();
  }
  System.out.println("Enter the second array elements:");
  for(i=0;i<5;i++)
  {
      b[i]=scn.nextInt();
  }
  for(i=0;i<a.length;i++)
  {
     if(a[i]%2==0)
     {
       for(j=0;j<b.length;j++)
       {
          if(a[i]==b[j])
          {
              c[k]=a[i];
              k++;
              break;
          }
       }
     }
  }
  int result[]=new int[k];
  for(i=0;i<k;i++)
  {
      result[i]=c[i];
  }
  System.out.print("The Resulting Array is:");
  for(i=0;i<result.length;i++)
  {
      System.out.print(result[i]+" ");
  }
  }
}