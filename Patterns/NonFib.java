/*
4
6 10
7 11 14
9 12 15 16
*/

import java.util.*;

class NonFib {
	static int size(int n) {
		if (n == 1)
			return 1;
		return n + size(n - 1);
	}

	static boolean fib(int d) {
		int a = 0, b = 1;
		while (a <= d) {
			if (a == d)
				return true;
			int c = a + b;
			a = b;
			b = c;
		}
		return false;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int f = size(n);
		int arr[] = new int[f];
		int k = 0;
		for (int i = 1; k < f; i++) {
			if (!fib(i)) {
				arr[k++] = i;
			}
		}
		int c1 = 0;
		for (int i = 1; i <= n; i++) {
			int t1 = n - 1, t2 = c1;
			for (int j = 1; j <= i; j++) {
				System.out.print(arr[t2] + " ");
				t2 += t1;
				t1--;
			}
			System.out.println();
			c1++;
		}
	}

}