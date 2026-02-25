import java.util.*;
class Form {
    public static void main(String[] args) {
      int digits[]=new int[4];
      Scanner scn=new Scanner(System.in);
      System.out.println("Enter 4 digits:");
      for(int i=0;i<4;i++)
      {
          digits[i]=scn.nextInt();
      }
      Arrays.sort(digits);
      int smallest=digits[0]*1000+digits[1]*100+digits[2]*10+digits[3]*1;
      int largest=digits[3]*1000+digits[2]*100+digits[1]*10+digits[0]*1;
      System.out.println("Smallest number :"+ smallest);
      System.out.println("Largest number:"+ largest);
    }
}