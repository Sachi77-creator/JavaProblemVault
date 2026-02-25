import java.util.*;
class Employee {
    int empId;
    String name;
    double salary;
    Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }
    void display() {
        System.out.println("ID: " + empId + ", Name: " + name + ", Salary: " + salary);
    }
}
public class c4
{
  public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    LinkedList<Employee> emp=new LinkedList<>();
    System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for employee " + (i + 1) + ":");
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine(); 
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            emp.add(new Employee(id, name, salary));
     }
     System.out.println("All Employee Details:");
     for(Employee e:emp)
     {
        e.display();
     }
        emp.addFirst(new Employee(7,"Dhoni",100000));
        System.out.print("\nEnter Employee ID to delete: ");
        int delId = sc.nextInt();
        boolean found = false;
        Iterator<Employee> it = emp.iterator();
        while (it.hasNext()) {
            Employee e = it.next();
            if (e.empId == delId) 
            {
                it.remove();
                found = true;
                System.out.println("Employee with ID " + delId + " removed successfully.");
                break;
            }
        }
        if (!found) {
            System.out.println("Employee with ID " + delId + " not found.");
        }
     System.out.println("Final Employee Details:");
     for(Employee e:emp)
     {
        e.display();
     }
   }
}
