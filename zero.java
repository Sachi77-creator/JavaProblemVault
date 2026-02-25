import java.io.*;
import java.io.IOException; 
public class zero {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        if (b == 0) {
            throw new ArithmeticException("Divide by zero error!");
        }
        int result = a / b;
        System.out.println("Result: " + result);
    }
}
