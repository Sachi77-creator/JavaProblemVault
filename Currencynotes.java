import java.util.Scanner;

public class CurrencyNotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the amount: ");
        int amount = sc.nextInt();
        
        int[] denominations = {2000, 500, 100, 50, 20, 10, 5, 2};
        
        System.out.println("Minimum number of notes:");
        
        for (int note : denominations) {
            if (amount >= note) {
                int count = amount / note;
                amount = amount % note;
                System.out.println("Rs " + note + " : " + count);
            }
        }
        
        if (amount != 0) {
            System.out.println("Remaining amount Rs " + amount + " cannot be represented with given denominations.");
        }
    }
}
