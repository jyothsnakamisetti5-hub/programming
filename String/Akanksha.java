import java.util.*;
import java.io.*;

class Akanksha {
    static PrintStream p = System.out;

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        String a = "jyothsna";
        int n = a.length();
        String ans = "";
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                String t = a.substring(i, j + 1);
                Boolean b = true;
                for (int p = 0; p < t.length(); p++) {
                    for (int q = p + 1; q < t.length(); q++) {
                        if (t.charAt(p) == t.charAt(q)) {
                            b = false;
                            break;
                        }
                    }
                }
                if (b) {
                    if (ans.length() < t.length()) {
                        ans = t;
                    }
                }
            }
        }
        p.print(ans);
    }
}