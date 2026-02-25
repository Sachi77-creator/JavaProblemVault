import java.util.*;
public class employee
{
  int emp_id;
  String name;
  boolean isPermanent;
  employee(int emp_id,String name,boolean isPermanent)
  {
   this.emp_id=emp_id;
   this.name=name;
   this.isPermanent=isPermanent;
  }
  String integertobin()
  {
        return Integer.toBinaryString(emp_id);
  }
  String integertohex() 
  {
        return Integer.toHexString(emp_id);
  }
  void display()
  {
   System.out.println("The Employee id in decimal format:"+emp_id);
   System.out.println("The Employee id in binary format:"+ integertobin());
   System.out.println("The Employee id in hexadecimal format:"+integertohex());
   System.out.println("The name of the employee :"+name);
   System.out.println("The permanent status of the employee:"+isPermanent);
  }
  public static void main(String[]args)
  {
   int emp_id;
   String name;
   boolean isPermanent;
   System.out.println("Enter the details :");
   Scanner scn=new Scanner(System.in);
   System.out.print("Employee ID (integer): ");
   emp_id=scn.nextInt();
   scn.nextLine();
   System.out.print("Name: ");
   name=scn.nextLine();
   System.out.print("Is Permanent (true/false): ");
   isPermanent=scn.nextBoolean();
   employee emp =new employee(emp_id,name,isPermanent);
   emp.display();
   scn.close();
  }
}