//package dsa;

import java.util.*;

public class Paranthesis {

    static boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}');
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
 
        Stack<Integer> st = new Stack<>();
        boolean[] valid = new boolean[s.length()];

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                st.push(i);
            }
            else {
                if (!st.isEmpty() && 
                    isMatching(s.charAt(st.peek()), ch)) {
 
                    valid[st.pop()] = true;
                    valid[i] = true;

                } else {
                    st.clear();
                }
            }
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (valid[i]) {
                result.append(s.charAt(i));
            }
        }

        if (result.length() == 0) {
            System.out.println("NO VALID PARENTHESES");
        } else {
            System.out.println(result);
        }
    }
}


