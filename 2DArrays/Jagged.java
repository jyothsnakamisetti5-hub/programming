//5.	Find average of all odd numbers from 2D array.

import java.util.*;

public class Jagged {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row size:");
        int r = sc.nextInt();
        System.out.println("enter column size");

        int z[][] = new int[r][];
        int sum = 0, co = 0;
        for (int i = 0; i < r; i++) {
            int c = sc.nextInt();
            z[i] = new int[c];
            for (int j = 0; j < c; j++) {
                z[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < z[i].length; j++) {
                if (z[i][j] % 2 == 1) {
                    sum += z[i][j];
                    co++;
                }
            }
        }
        System.out.println("average of 2d array is " + sum / co);
    }
}
