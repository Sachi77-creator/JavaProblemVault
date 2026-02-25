import java.util.*;
class Bowl
{
    int length;
    int depth;
    Bowl(int l, int d) 
    {
        length = l;
        depth = d;
    }
}
public class BowlNesting 
{
    public static int findMaxNest(Bowl[] bowls) 
    {
        Arrays.sort(bowls, (a, b) -> 
        {
            if (a.length == b.length)
                return a.depth - b.depth;
            return a.length - b.length;
        });
        int count = 1;  
        Bowl current = bowls[0];
        for (int i = 1; i < bowls.length; i++) 
            {
                if (bowls[i].length > current.length && bowls[i].depth > current.depth) 
                {
                count++;
                current = bowls[i];
                }
            }
        return count;
}
public static void main(String[] args) 
{
            Bowl[] bowls = {
            new Bowl(5, 4),
            new Bowl(6, 4),
            new Bowl(6, 7),
            new Bowl(2, 3)
        };
        int result = findMaxNest(bowls);
        System.out.println("Maximum nested bowls: " + result);
    }
}
