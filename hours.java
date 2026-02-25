import java.util.*;
public class hours 
{
    int n;
    int[] emp_id;
    int[] ex_hrs;
    hours() 
    {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number of employees: ");
        n = scn.nextInt();
        emp_id = new int[n];
        ex_hrs = new int[n];
        for (int i = 0; i < n; i++) 
        {
            System.out.println("Enter details for employee " + (i + 1) + ":");
            System.out.print("Employee ID: ");
            emp_id[i] = scn.nextInt();
            while (true)  
            {
                System.out.print("Extra hours (0–9): ");
                ex_hrs[i] = scn.nextInt();
                if (ex_hrs[i] >= 0 && ex_hrs[i] <= 9) break;
                System.out.println("Invalid! Enter a value between 0 and 9.");
            }
        }
    }
    void sortDescending() 
    {
        class Local 
        {
            void sort() 
            {
               for(int i = 0; i < n - 1; i++) 
               {
                    for (int j = i + 1; j < n; j++) 
                    {
                        if (ex_hrs[i] < ex_hrs[j]) 
                        {
                            int temp = ex_hrs[i];
                            ex_hrs[i] = ex_hrs[j];
                            ex_hrs[j] = temp;
                            int tempId = emp_id[i];
                            emp_id[i] = emp_id[j];
                            emp_id[j] = tempId;
                        }
                    }
                }
            }
        }
        Local l = new Local();
        l.sort();
    }
    static class Stack 
    {
     static String[] generateTokens(hours t) 
      {
        String[] tokens = new String[t.n];
        for (int i = 0; i < t.n; i++) 
         {
            int lastThree = t.emp_id[i] % 1000;
            tokens[i] = t.ex_hrs[i] + String.format("%03d", lastThree);
         }
        return tokens;
      }
    }
   abstract class Heading {
     abstract void showHeading();
  }
  class Inner {
    void printResults(String[] tokens) {
        Heading h = new Heading() 
         {
            void showHeading() 
             {
                System.out.println("\n--- Employee Tokens ---");
             }
         };
        h.showHeading();
        for (int i = 0; i < n; i++) {
            System.out.println("Employee ID: " + emp_id[i] + ", Extra Hours: " + ex_hrs[i] + ", Token: " + tokens[i]);
        }
     }
  }
    public static void main(String[] args) {
    hours obj = new hours();
    obj.sortDescending();
    String[] tokens = Stack.generateTokens(obj); // Fixed line
    Inner in = obj.new Inner();
    in.printResults(tokens);
}
}
