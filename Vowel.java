import java.io.*;
public class Vowel {
    static boolean isVowel(int x) 
    {
        char c = (char) x;
        String s = "aeiouAEIOU";
        return s.indexOf(c) != -1;
    }
    public static void main(String[] args) {
        int count = 0;
        try 
        {
            FileWriter fw = new FileWriter("Original.txt");
            fw.write("Hello World! This is java programming");
            fw.close();
        } catch (Exception e)
        {
            System.out.println(e);
        }
        try 
        {
            FileReader fr = new FileReader("Original.txt");
            FileWriter f = new FileWriter("Copy.txt");
            int c;
            while ((c = fr.read()) != -1) {
                f.write((char) c);
                if (isVowel(c)) {
                    count++;
                }
            }
            fr.close();
            f.close();
            System.out.println("Content copied from Original.txt to Copy.txt");
        } catch (Exception e) {
            System.out.println(e);
        }
        try
        {
           FileWriter s=new FileWriter("Detect.txt");
           s.write("No. of Vowels Count:"+count);
           s.close();
        }
        catch(Exception e)
        {
          System.out.println(e);
        }
        System.out.println("Total Vowel Count: " + count);
    }
}
