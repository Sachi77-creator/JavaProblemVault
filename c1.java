/*Create a Java program using HashMap<Integer, String> to store Employee details where key = Employee ID and value = Employee Name.
Perform the following operations:
1. Insert at least 5 employee details into the map.
2. Display all entries in the map.
3. Search for an Employee by ID.
4. Remove one Employee entry from the map.
5. Display the map again after deletion*/
import java.util.*;
public class c1
{
  public static void main(String args[])
  {
     HashMap<Integer,String> m1=new HashMap<>();
     m1.put(1,"Sachin");
     m1.put(2,"Dhoni");
     m1.put(3,"Rohit");
     m1.put(4,"Virat");
     m1.put(5,"Kapil");
     System.out.println("All Entries:"+m1);
     Scanner scn=new Scanner(System.in);
     System.out.println("Enter an ID to search:");
     int id=scn.nextInt();
     boolean has=m1.containsKey(id);
     if(has)
     {
       System.out.println("The Employee id:"+id+" ,"+"Name:"+m1.get(id));
     }
     else
       System.out.println("The Employee Not found with id="+id);
     m1.remove(4);
     System.out.println("All Entries after removing one employee:"+m1);
   }
}

     