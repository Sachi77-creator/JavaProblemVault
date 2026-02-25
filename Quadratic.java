import java.util.*;
class equation
{
   static int a,b,c;
   static double r1,r2,rp,ip,d;
   equation(int a,int b,int c)
   {
     this.a=a;
     this.b=b;
     this.c=c;
   }
   static class find
   {
      static void calc()
      {
         d=(b*b)-(4*a*c);
         if(d>0)
         {
            r1= (-b+Math.sqrt(d))/(2.0*a);
            r2= (-b-Math.sqrt(d))/(2.0*a);
         }
         else if(d==0)
         {
            r1=r2=(-b)/(2.0*a);
         }
         else
         {
            rp=-b/(2.0*a);
            ip=Math.sqrt(-d)/(2.0*a);
         }
       }
     }
    void display()
    {
        find.calc();
        if(a==0)
        {
           System.out.println("The equation is not quadratic!");
           return;
        }
        else
        {
           if(d>0)
           {
             System.out.println("Two distinct Real Roots");
             System.out.println("Root 1 ="+r1);
             System.out.println("Root 2 ="+r2);
            }
            else if(d==0)
            {
              System.out.println("Two Real Roots");
               System.out.println("Root 1 ="+r1);

            }
            else
            {
              System.out.println("Two Complex Roots");                             
              System.out.println("Root 1 ="+rp+"+i"+ip);
              System.out.println("Root 1 ="+rp+"-i"+ip);
             }
       }
   }
}

public class Quadratic
 {
  public static void main(String args[])
   {
      Scanner scn=new Scanner(System.in);
       System.out.println("Enter a,b,c of the quadratic equation:");
       int a,b,c;
       a=scn.nextInt();
       b=scn.nextInt();
       c=scn.nextInt();
       equation obj=new equation(a,b,c);
       obj.display();
    }
  }
     

    