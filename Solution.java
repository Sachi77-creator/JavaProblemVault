import java.util.*;

public class Solution {
    public static void solve() {
       Scanner scn = new Scanner(System.in);
       int n = scn.nextInt();
       int i = 1;
       while (i <= n) {
           int j = 1;
           while (j <= n) {
               if (j == 1 || i == 1 || j == n) {
                   System.out.print("* ");
               } else {
                   System.out.print("  ");
               }
               j++;
           }
           System.out.println();
           i++;
       }
       scn.close(); // Bonus tip: close the Scanner to avoid resource leaks
    }

    public static void main(String[] args) {
        solve();
    }
}