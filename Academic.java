import java.util.*;
class Student {
    String college, department;
    int[][] internalMarks;
    int[][] externalMarks;
    int[] total;
    int numStudents;
    Scanner sc = new Scanner(System.in);
    Student(String college, String department, int numStudents) {
        this.college = college;
        this.department = department;
        this.numStudents = numStudents;
        internalMarks = new int[numStudents][3];
        externalMarks = new int[numStudents][3];
        total = new int[numStudents];
    }
    void inputMarks() {
        System.out.println("College: " + college + ", Department: " + department);
        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter Internal marks for Student " + (i + 1) + ":");
            for (int j = 0; j < 3; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                internalMarks[i][j] = sc.nextInt();
            }
            System.out.println("Enter External marks for Student " + (i + 1) + ":");
            for (int j = 0; j < 3; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                externalMarks[i][j] = sc.nextInt();
            }
        }
    }
    void calculateTotal() {
        System.out.println("Overriden Method");
    }
    void displayGrade() {
        for (int i = 0; i < numStudents; i++) {
            int mark=total[i]/3;
            System.out.print("Student " + (i + 1) + " Grade: ");
            if (mark >= 90) 
                 System.out.println("S");
            else if(mark>= 80) 
                 System.out.println("A+");
            else if (mark>= 70)
                 System.out.println("A");
            else if (mark >= 60) 
                 System.out.println("B+");
            else if (mark >= 50)
                 System.out.println("B");
            else 
                 System.out.println("U");
        }
    }
    void displayTotal() {
        for (int i = 0; i < numStudents; i++) {
            System.out.println("Total marks for Student " + (i + 1) + ": " + total[i]);
        }
    }
}
class PartTime extends Student {
    PartTime(int n) {
        super("MIT", "CT", n);
    }
    void calculateTotal() {
        for (int i = 0; i < numStudents; i++) {
            int studentTotal = 0;
            for (int j = 0; j < 3; j++) {
                int internal = (int)(internalMarks[i][j] * 0.5);
                int external = (int)(externalMarks[i][j] * 0.5);
                studentTotal += internal + external;
            }
            total[i] = studentTotal;
        }
    }
}
class FullTime extends Student {
    FullTime(int n) {
        super("MIT", "CT", n);
    }
    void calculateTotal() {
        for (int i = 0; i < numStudents; i++) {
            int studentTotal = 0;
            for (int j = 0; j < 3; j++) {
                int internal = (int)(internalMarks[i][j] * 0.4);
                int external = (int)(externalMarks[i][j] * 0.6);
                studentTotal += internal + external;
            }
            total[i] = studentTotal;
        }
    }
}
public class Academic {
    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int num1,num2;
        System.out.print("Enter no.of part-time students:");
        num1=scn.nextInt();
        System.out.print("Enter no.of full-time students:");
        num2=scn.nextInt();    
        System.out.println("----- Part Time Students -----");
        PartTime pt = new PartTime(num1);
        pt.inputMarks();
        pt.calculateTotal();
        pt.displayTotal();
        pt.displayGrade();
        System.out.println("\n----- Full Time Students -----");
        FullTime ft = new FullTime(num2);
        ft.inputMarks();
        ft.calculateTotal();
        ft.displayTotal();
        ft.displayGrade();
    }
}
