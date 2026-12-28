
/*3.	Find second largest number from 2D-array.
Input : 3
             12 38 5
             17 98 69
             34 45 60

Output : 69
 */
import java.util.*;

public class P3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int max = 0, max2 = 0;
        int z[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                z[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (z[i][j] > max) {
                    max2 = max;
                    max = z[i][j];

                }
            }
        }
        System.out.println("Second highest  " + max2);

    }

}
