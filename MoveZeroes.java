import java.util.*;

public class MoveZeroes {
    public static void main(String[] args) {
        int a[] = { 5, 0, 6, 7, 0, 0, 3, 0 };
        int i = 0, j = 0;
        for (i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                a[j] = a[i];
                if (i != j)
                    a[i] = 0;
                j++;
            }

        }
        System.out.print(Arrays.toString(a));

    }
}
