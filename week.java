import java.util.*;

class week 
{
    int hours,money;
    week()
    {
       
    }
    week(int hours,  int money) 
    {
        this.hours = hours;
        this.money = money;
    }
    int calculateperday() 
    {
        if (hours <= 40) 
        {
            return hours * money;
        } else 
        {
            double n = 1.5 * hours * money;
            return (int) n;
        }
    }

    int calculateperweek() 
    {
        return calculateperday() * 7;
    }

    static int calculatewages(week s) 
    {
        int wages = 0;
        wages += s.calculateperweek();
        return wages;
    }

    void display() 
    {
        System.out.println("The individual pay of the employee is: " + calculateperday());
        System.out.println("The weekly pay of the employee is: " + calculateperweek());

    }
    static int  count = 0, i = 0;
    public static void main(String args[])
    {
        int hours, money;
        int sum = 0;
        boolean choice = true;
        Scanner scn = new Scanner(System.in);
        do
         {
            System.out.println("Enter the details for employee: " + (i + 1));
            System.out.print("Enter the hours worked: ");
            hours = scn.nextInt();
            System.out.print("Enter the wages for employee: ");
            money = scn.nextInt();
            if (hours < 0 || money < 0) 
            {
                continue;
            } else 
            {
                week s = new week(hours,  money);
                System.out.println("The Employee " + (i + 1) + " details");
                s.display();
                int m = calculatewages(s);
                sum += m;
                count++;
                i++;
            }
            System.out.print("Enter the choice (true/false): ");
            choice = scn.nextBoolean();
            if(!choice)
              break;
            else
              continue;
        } while (choice);
        System.out.println("The total number of employees: " + count);
        System.out.println("The total wages of the employees: " + sum);
    }
}
