import java.util.*;
class Book
{ 
    String bk_title,author;
    double price;
    int year,dayslate,fineperday;
    Book(String b,String a,double p,int y,int f)
    {
     this.bk_title=b;
     this.author=a;
     this.price=p;
     this.year=y;
     this.fineperday=f;
     this.dayslate=0;
    }
    void setdayslate(int d)
    {
     this.dayslate=d;
    }
    int calculatefine()
    {
      return fineperday*dayslate;
    }
    void display()
    {
      System.out.println("The Book Title:"+bk_title);
      System.out.println("The Author's name:"+author);
      System.out.println("The price of the book:"+price);
      System.out.println("The year of publication:"+year);
      System.out.println("The No. of days(late) to return the book:"+ dayslate);
      System.out.println("Fine Per Day: $" + fineperday);
      System.out.println("The fine charged:"+calculatefine());
      System.out.println("-----------------------------");
    }
}
public class Library
{
     public static void main(String args[])
     {
      Scanner scn=new Scanner(System.in);
      Book person1=new Book("Ramayanam","Valmiki",500.0,1765,2);
      Book person2=new Book("Kambaramayanam","Kambar",700.0,1890,3);
      int late1,late2;
      System.out.println("Enter the number of days late for Book1:");
      late1=scn.nextInt();
      System.out.println("Enter the number of days late for Book2:");
      late2=scn.nextInt();
      System.out.println("---The Book 1 Details---");
      person1.setdayslate(late1);
      person1.calculatefine();
      person1.display();  
      System.out.println("---The Book 2 Details---");
      person2.setdayslate(late2);
      person2.calculatefine();
      person2.display();
    }
}
