import java.util.*;
class Library {
    int id;
    int rollNo;
    int days;
    int fine;
    Library(int id, int rollNo, int days) {
        this.id = id;
        this.rollNo = rollNo;
        this.days = days;
    }
    void calculateFine() {
        fine = 0;
    }
    void calculateFine(int extraDays) {
        fine = extraDays * 10;
    }
    void display() {
        System.out.println("Book ID: " + id);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Days Borrowed: " + days);
    }
}
class UG extends Library {
    UG(int id, int rollNo, int days) {
        super(id, rollNo, days);
        calculateFine();
        display();
    }
    void calculateFine() {
        if (days <= 15) {
            fine = 0;
        } else if (days <= 25) {
            fine = (days - 15) * 5;
        } else {
            fine = (10 * 5) + (days - 25) * 10;
        }
    }
    void display() {
        System.out.println("Category: UG Student");
        super.display();
        System.out.println("Total Fine: RS." + fine);
        System.out.println("-----------------------");
    }
}
class PG extends Library {
    PG(int id, int rollNo, int days) {
        super(id, rollNo, days);
        if (days <= 30) {
            fine = 0;
        } else {
            int extraDays = days - 30;
            calculateFine(extraDays); 
            display();
           }
    }
    void calculateFine(int extraDays) {
        if (extraDays <= 10) {
            fine = extraDays * 5;
        } else {
            fine = (10 * 5) + (extraDays - 10) * 10;
        }
   }
    void display() {
        System.out.println("Category: PG Student");
        super.display();
        System.out.println("Total Fine: RS." + fine);
        System.out.println("-----------------------");
    }
}
class Faculty extends Library {
    Faculty(int id, int rollNo, int days) {
        super(id, rollNo, days);
        if (days <= 90) {
            fine = 0;
        } else {
            int extraDays = days - 90;
            calculateFine(extraDays); // overloaded version
        }
        display();
    }
    void calculateFine(int extraDays) {
        fine = extraDays * 10;
    }
    void display() {
        System.out.println("Category: Faculty");
        super.display();
        System.out.println("Total Fine: RS." + fine);
        System.out.println("-----------------------");
    }
}
public class College {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            int id, rollNo, days;
            System.out.println("========== Library Fine Menu ==========");
            System.out.println("1. UG Student");
            System.out.println("2. PG Student");
            System.out.println("3. Faculty");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    System.out.print("Enter Roll Number: ");
                    rollNo = sc.nextInt();
                    System.out.print("Enter Days Borrowed: ");
                    days = sc.nextInt();
                    new UG(id, rollNo, days);
                   break;
                case 2:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    System.out.print("Enter Roll Number: ");
                    rollNo = sc.nextInt();
                    System.out.print("Enter Days Borrowed: ");
                    days = sc.nextInt();
                    new PG(id, rollNo, days);
                    break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    System.out.print("Enter Roll Number: ");
                    rollNo = sc.nextInt();
                    System.out.print("Enter Days Borrowed: ");
                    days = sc.nextInt();
                    new Faculty(id, rollNo, days);
                    break;
                case 4:
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
