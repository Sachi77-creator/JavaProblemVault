import java.util.Scanner;
class large{
    public static void main(String args[]){
        int num,d,digit,temp,position=0,placevalue;
        boolean found =false;
        Scanner scn=new Scanner(System.in);
        System.out.println("Enter a number");
        num=scn.nextInt();
        System.out.println("Enter a digit");
        digit=scn.nextInt();
        String[] places={"unit","tens","hundreds","Thousand","lakhs"};
        temp=num;
        while(temp!=0)
        {
          d=temp%10;
          if(d==digit)
          {
              found=true;
              break;
          }
          temp/=10;
          position++;
        }
        if(found)
        {
         System.out.println("Place:"+places[position]);
          placevalue=digit*(int)Math.pow(10,position);
         System.out.println("Place value:"+placevalue);
         System.out.println("Face value:"+digit);
        }
        else
         System.out.println("Error in places");
          }
    }
