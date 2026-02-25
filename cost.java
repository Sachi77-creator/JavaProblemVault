import java.util.*;
public class cost
{
  public static int t=0;
  public static void main(String args[])
  {
    int cost[][]=new int[2][3];
    int i,j;
    cost[0][0]=11;
    cost[0][1]=35;
    cost[0][2]=12;
    cost[1][0]=14;
    cost[1][1]=45;
    cost[1][2]=18;
    for(i=0;i<1;i++)
    {
     for(j=0;j<3;j++)
     {
       if(j==0)
       {
          t=t+cost[i][j]*2000;
       }
       else if(j==1)
       {
           t=t+cost[i][j]*100;
       }
       else
       {
           t=t+cost[i][j]*1000;
       }
     }
    }
    for(i=1;i<2;i++)
    {
     for(j=0;j<3;j++)
     {
       if(j==0)
       {
           t=t+cost[i][j]*2000;
       }
        else if(j==1)
       {
           t=t+cost[i][j]*100;
       }
       else
       {
           t=t+cost[i][j]*1000;
       }
     }
    }
    System.out.println("The total amount is:"+t);
  }
}