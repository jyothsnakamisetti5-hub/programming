/*2.	Search for a number in 2D array.
Input : 4
            10 4 7 12 
             8 7 12 6 
             17 21 2 42
             11 34 58 7
             34
Output : Found*/

import java.util.*;

public class P2 {
    public static void main(String[] args) {
        // int z[][]={{10,4,7,12},{8,7,12,6},{17,21,2,42},{11,34,58,7}};
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int z[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                z[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter number to find");
        int f = sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (z[i][j] == f) {
                    System.out.println("found");
                }
            }
        }
    }
}
