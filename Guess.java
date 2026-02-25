import java.util.*;

class Guess{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean y = true;
        int count = 0;

        // Generate random number between 0 and 9
        int randomnum = (int)(Math.random() * 10);

        while (y) {
            System.out.print("Enter your guessing number (0 to 9): ");
            int number = sc.nextInt();

            // Check for invalid input
            if (number < 0 || number > 9) {
                System.out.println("Invalid Input! Please enter a valid number between 0 and 9.");
                continue;
            }

            // Check if guessed correctly
            if (number == randomnum) {
                System.out.println("You have guessed the number: " + number);
                y = false;
            } 
            // If guess is higher
            else if (number > randomnum) {
                System.out.println("Your guess is greater than the number.");
                count++;
            } 
            // If guess is lower
            else {
                System.out.println("Your guess is less than the number.");
                count++;
            }
        }

        System.out.println("No. of attempts: " + count);
        sc.close();
    }
}
