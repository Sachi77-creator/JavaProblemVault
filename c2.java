import java.util.*;
public class c2
{
 public static void main(String args[])
 {
   HashSet<String> s1=new HashSet<>();
   HashSet<String> s2=new HashSet<>();
   s1.add("Captain America");
   s1.add("Thor");
   s1.add("Ironman");
   s1.add("Starlord");
   s2.add("Black widow");
   s2.add("Thanos");
   s2.add("Spiderman");
   s2.add("Ironman");
   s2.add("Thor");
   System.out.println("The Students who attended java Workshop: "+s1);
   System.out.println("The students who attended python workshop:"+s2);
   s1.retainAll(s2);
   System.out.println("The Students who attended both workshop: "+s1);
 }
}