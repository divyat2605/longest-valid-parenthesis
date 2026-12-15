//We use a stack to track the indices of unmatched'('.
// We also store the index of the last unmatched ')' to find the length of next valid substring.

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string:");
        String s = sc.nextLine();

        Stack<Integer> st = new Stack<>();
        st.push(-1);

        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                st.push(i);
            }
            else {
                st.pop();

                if (st.isEmpty()) {
                    st.push(i);
                }
                else {
                    int len = i - st.peek();
                    maxLen = Math.max(maxLen, len);
                }
            }
        }

        System.out.println("Longest valid parentheses length: " + maxLen);

        sc.close();
    }
}

// Time Complexity: O(n) - Traversing the string once.
// Space Complexity: O(n) - Stack can store up to n indices.
// Where n is length of the input string.