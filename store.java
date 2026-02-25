import java.util.*;
class grocery
{
 int quantity;
 double price;
 String name;
 grocery(int quantity, double price, String name)
 {
  this.quantity=quantity;
  this.price=price;
  this.name=name;
  }
  double totalvalue()
  {
    return quantity*price;
  }
  void simulate()
  {
  --quantity;
    System.out.println("The quantity after one unit sale:"+quantity);
  }
  void display()
  {
  System.out.println("\nName :"+name);
  System.out.println("Quantity: "+quantity);
  System.out.println("Unit price: Rs."+price);
  System.out.println("Total Value: Rs." + totalvalue());
  String valueLabel = (totalvalue() > 1000) ? "High Value" : "Low Value";
  System.out.println("Item Label: " + valueLabel);
  simulate();
  if ((quantity & 1) == 0)
         System.out.println("Remaining quantity is EVEN");
   else
         System.out.println("Remaining quantity is ODD");
   }
}
  
public class store
{
 public static void main(String args[])
 {
   int n;
   int quantity;
   double price;
   String name;
   Scanner scn=new Scanner(System.in);
   System.out.print("Enter the number of grocery items:");
   n=scn.nextInt();
   scn.nextLine();
   grocery[] gr=new grocery[n];
   double grandtotal = 0;
   for(int i=0;i<n;i++)
   {
     System.out.println("Enter details for grocery item:"+" "+(i+1));
     System.out.print("Enter the name of the item:");
     name=scn.nextLine();
     System.out.print("Enter the quantity of the item:");
     quantity=scn.nextInt();
     System.out.print("Enter the price of the item:");
     price=scn.nextDouble();
     scn.nextLine();
     gr[i]=new grocery(quantity, price,name);    
     grandtotal += gr[i].totalvalue();
     gr[i].display(); 
   }
    System.out.println("\n=================================");
    if (grandtotal > 2000) 
     {
         System.out.println("Congrats! You get a 5% discount.");
         grandtotal -= grandtotal * 0.05;
         System.out.println("The amount to pay after discount is:"+grandtotal);
     }
    else
        System.out.println("The amount to pay is:"+grandtotal);
      }
}