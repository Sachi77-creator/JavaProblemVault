import java.io.*;
public class MIT {
    public static void main(String args[]) {
        int count = 0;
        try {
            FileOutputStream fos = new FileOutputStream("File.dat");
            String content = "Welcome To MIT";
            fos.write(content.getBytes());            
            fos.close();
        } catch (Exception e) {
            System.out.println("An error occurred in output stream");
            System.out.println(e);
        }
        try {
            FileInputStream fis = new FileInputStream("File.dat");
            FileOutputStream f = new FileOutputStream("Copy.dat");
            int c = fis.read();
            while (c != -1) {
                f.write(c);                 
                System.out.print((char) c);                
                count++;
                c = fis.read();
            }
            fis.close();
            f.close();
        } catch (Exception e) {
            System.out.println("An error occurred in input/output stream");
            System.out.println(e);
        }
        System.out.println("\nTotal Characters: " + count);
    }
}
