import java.util.Scanner;
class ProductDetails {
    String productName;
    int productQuantity;
    double productPrice;
    double totalCost;
    double discountAmount;
    String productLabel;
    String quantityType;
    ProductDetails(String name, int quantity, double price) {
        this.productName = name;
        this.productQuantity = quantity;
        this.productPrice = price;
    }
    public static void createProductDetails(int n) {
        Scanner sc = new Scanner(System.in);
        ProductDetails[] products = new ProductDetails[n];
        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Product Quantity: ");
            int quantity = sc.nextInt();

            System.out.print("Enter Product Price: ");
            double price = sc.nextDouble();
            sc.nextLine(); 

            products[i] = new ProductDetails(name, quantity, price);
            products[i].calculateTotalCost();
        }

        for (ProductDetails product : products) {
            product.displayProductDetails();
        }

        sc.close();
    }

    public void calculateTotalCost() {
        totalCost = productPrice * productQuantity;
        if (totalCost > 2000) {
            discountAmount = totalCost * 0.05;
            totalCost -= discountAmount;
        }
        productQuantity--;
        productLabel = (totalCost > 1000) ? "Premium Product" : "Regular Product";
        quantityType = (productQuantity % 2 == 0) ? "Even" : "Odd";
    }
    public void displayProductDetails() {
        System.out.println("\nProduct Name: " + productName);
        System.out.println("Product Price: " + productPrice);
        System.out.println("Discount Amount: " + discountAmount);
        System.out.println("Total Cost After Discount: " + totalCost);
        System.out.println("Remaining Quantity: " + productQuantity + " (" + quantityType + ")");
        System.out.println("Product Label: " + productLabel);
    }
}
public class ProductStore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Products: ");
        int num = sc.nextInt();
        sc.nextLine();

        ProductDetails.createProductDetails(num);

        sc.close();
    }
}

