import java.util.*;
public class excep {
    public static void main(String[] args) {
        int a;
        try{
            Scanner scn=new Scanner(System.in);
            System.out.println("Enter an integer:-1");
            a=scn.nextInt();
            if(a<0)
            {
              throw new ArithmeticException("Not An integer");
            }
            else{
                System.out.println(a);
            }
    }
    catch(ArithmeticException e)
    {
        System.out.println(e);
    }
}
}
