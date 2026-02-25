import java.io.*;
import java.util.*;
class serial {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter customer count:");
        int n = scan.nextInt();
        for (int i = 0; i < n; i++) 
        {
            scan.nextLine();
            System.out.println("Customer " + (i + 1));
            System.out.println("Enter Customer name:");
            String name = scan.nextLine();
            System.out.println("Enter Customer number:");
            int number = scan.nextInt();
            System.out.println("Enter balance:");
            int balance = scan.nextInt();
            customer cust = new customer(name, number, balance);
            System.out.println("Before serialization and deserialization:");
            cust.display();
            FileOutputStream fo = null;
            ObjectOutputStream os = null;
            try {
                fo = new FileOutputStream("try" + i + ".ser");
                os = new ObjectOutputStream(fo);
                os.writeObject(cust);
            } catch (IOException e) {
                System.out.println("Serialization error: " + e);
            } finally {
                try {
                    if (os != null) os.close();
                    if (fo != null) fo.close();
                } catch (IOException e) {
                    System.out.println("Error closing streams: " + e);
                }
            }
        }
            for (int i = 0; i < n; i++) {
            FileInputStream fi = null;
            ObjectInputStream is = null;
            try {
                fi = new FileInputStream("try" + i + ".ser");
                is = new ObjectInputStream(fi);
                customer cust = (customer) is.readObject();
                System.out.println("Object after deserialization:");
                cust.display();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Deserialization error: " + e);
            } finally {
                try {
                    if (is != null) is.close();
                    if (fi != null) fi.close();
                } catch (IOException e) {
                    System.out.println("Error closing streams: " + e);
                }
            }
        }
    }
}

class customer implements Serializable {
    String name;
    int number;
    transient int balance;
    customer(String name, int number, int balance) {
        this.name = name;
        this.number = number;
        this.balance = balance;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Customer number: " + number);
        System.out.println("Balance: " + balance);
    }
}
