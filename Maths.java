package geometry;

import java.util.Scanner;

public class Circle {
    private int radius;

    public Circle(Scanner scn) {
        System.out.print("Enter the radius of the circle: ");
        this.radius = scn.nextInt();
    }

    public void displayArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Area of the Circle: " + area);
    }

    public void displayPerimeter() {
        double perimeter = 2 * Math.PI * radius;
        System.out.println("Perimeter of the Circle: " + perimeter);
    }
}
package geometry;

import java.util.Scanner;

public class Rectangle {
    private int length, breadth;

    public Rectangle(Scanner scn) {
        System.out.print("Enter the length of the rectangle: ");
        this.length = scn.nextInt();
        System.out.print("Enter the breadth of the rectangle: ");
        this.breadth = scn.nextInt();
    }

    public void displayArea() {
        int area = length * breadth;
        System.out.println("Area of the Rectangle: " + area);
    }

    public void displayPerimeter() {
        int perimeter = 2 * (length + breadth);
        System.out.println("Perimeter of the Rectangle: " + perimeter);
    }
}

import Geometry.Circle;
import Geometry.Rectangle;
import java.util.Scanner;

public class Maths {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.println("== Circle ==");
        Circle circle = new Circle(scn);
        circle.displayArea();
        circle.displayPerimeter();

        System.out.println("\n== Rectangle ==");
        Rectangle rectangle = new Rectangle(scn);
        rectangle.displayArea();
        rectangle.displayPerimeter();

        scn.close();
    }
}
