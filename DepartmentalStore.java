import java.util.Scanner;
class Product 
{
    String name;
    double price;
    Product(String name, double price)
    {
        this.name = name;
        this.price = price;
    }
}
class Customer 
{
    int customerID;
    int[] purchases;  
    double totalPrice = 0;
     Customer(int id, int[] purchases, Product[] products)
        {
        this.customerID = id;
        this.purchases = purchases;
        for (int productIndex : purchases)
        {
            totalPrice += products[productIndex].price;
        }
    }
    void displaySummary(Product[] products) 
        {
        System.out.println("Customer ID: " + customerID);
        System.out.println("  Number of Products Purchased: " + purchases.length);
        System.out.println("  Products Purchased: ");
        for (int productIndex : purchases) {
            System.out.println("    - " + products[productIndex].name);
        }
        System.out.println("  Total Price: Rs. " + totalPrice);
        System.out.println();
    }
}

public class DepartmentalStore 
   {
    public static void main(String[] args) 
     {
        Scanner sc = new Scanner(System.in);
        Product[] products =
        {
            new Product("Milk", 40.0),
            new Product("Bread", 45.0),
            new Product("Eggs", 7.5),
            new Product("Butter", 80.0),
            new Product("Juice", 30.0)
        };
        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();
        int[][] purchaseJaggedArray = new int[n][];  // Jagged array: each row = purchased product indices
        Customer[] customers = new Customer[n];
        double overallTotal = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Customer ID for customer " + (i + 1) + ": ");
            int id = sc.nextInt();
            System.out.println("Enter product purchases (1 for purchased, 0 for not) for Customer ID " + id);
            int count = 0;
            int[] temp = new int[products.length];
            for (int j = 0; j < products.length; j++) 
                {
                System.out.print("  " + products[j].name + " (Rs. " + products[j].price + "): ");
                int choice = sc.nextInt();
                if (choice == 1) {
                    temp[count++] = j;  
                }
            }
            int[] purchasedIndices = new int[count];
            for (int k = 0; k < count; k++) 
            {
                purchasedIndices[k] = temp[k];
            }
            purchaseJaggedArray[i] = purchasedIndices;  
            customers[i] = new Customer(id, purchasedIndices, products);
            overallTotal += customers[i].totalPrice;
            System.out.println();
        }
        System.out.println("\n--- Customer Purchase Summary ---");
        for (Customer customer : customers) 
        {
            customer.displaySummary(products);
        }
        System.out.println("--- Overall Store Summary ---");
        System.out.println("Total Customers: " + n);
        System.out.println("Total Revenue: Rs. " + overallTotal);
    }
}
