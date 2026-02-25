import java.util.*;
public class c5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<String> orders = new ArrayDeque<>();
        while (true) {
            System.out.println("\n--- Restaurant Order Queue ---");
            System.out.println("1. Add (enqueue) order");
            System.out.println("2. Serve (dequeue) order");
            System.out.println("3. View next order to be served (peek)");
            System.out.println("4. Display all pending orders");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();  
            switch (choice) {
                case 1:
                    System.out.print("Enter order name: ");
                    String order = sc.nextLine();
                    orders.add(order);
                    System.out.println("Order '" + order + "' added to the queue.");
                    break;
                case 2:
                    if (orders.isEmpty()) {
                        System.out.println("No orders to serve!");
                    } else {
                        String served = orders.poll();
                        System.out.println("Order served: " + served);
                    }
                    break;
                case 3:
                    if (orders.isEmpty()) {
                        System.out.println("No orders pending!");
                    } else {
                        System.out.println("Next order to be served: " + orders.peek());
                    }
                    break;
                case 4:
                    if (orders.isEmpty()) {
                        System.out.println("No pending orders!");
                    } else {
                        System.out.println("Pending Orders: " + orders);
                    }
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }
    }
}
