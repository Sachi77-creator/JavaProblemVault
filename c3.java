import java.util.*;
public class c3{
    public static void main(String[] args) {
         ArrayList<Integer> marks = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of 10 students:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter mark " + (i + 1) + ": ");
            marks.add(sc.nextInt());
        }
        System.out.println("\nAll Marks: " + marks);
        int highest = Collections.max(marks);
        int lowest = Collections.min(marks);
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);
        System.out.print("\nDo you want to remove by (1) index or (2) value? Enter choice: ");
        int choice = sc.nextInt();
        if (choice == 1) {
            System.out.print("Enter index (0 to " + (marks.size() - 1) + "): ");
            int index = sc.nextInt();
            if (index >= 0 && index < marks.size()) {
                marks.remove(index);
                System.out.println("Removed mark at index " + index);
            } else {
                System.out.println("Invalid index!");
            }
        } else if (choice == 2) {
            System.out.print("Enter mark value to remove: ");
            Integer value = sc.nextInt();
            if (marks.remove(value)) {
                System.out.println("Removed mark: " + value);
            } else {
                System.out.println("Mark not found!");
            }
        } else {
            System.out.println("Invalid choice!");
        }
        System.out.println("\nMarks after removal: " + marks);
        sc.close();
    }
}
