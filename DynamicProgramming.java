// We use Dynamic Programming to store the length of the longest valid parentheses substring ending at each index.
// dp[i] represents the length of the longest valid substring ending at index i.

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string:");
        String s = sc.nextLine();

        int n = s.length();
        int[] dp = new int[n];

        int maxLen = 0;

        for (int i = 1; i < n; i++) {

            if (s.charAt(i) == ')') {

                // Case 1: Previous character is '('
                if (s.charAt(i - 1) == '(') {

                    if (i >= 2) {
                        dp[i] = dp[i - 2] + 2;
                    }
                    else {
                        dp[i] = 2;
                    }
                }

                // Case 2: Previous character is ')'
                else if (i - dp[i - 1] > 0 &&
                         s.charAt(i - dp[i - 1] - 1) == '(') {

                    if (i - dp[i - 1] >= 2) {
                        dp[i] = dp[i - 1] +
                                dp[i - dp[i - 1] - 2] + 2;
                    }
                    else {
                        dp[i] = dp[i - 1] + 2;
                    }
                }

                // Update maximum length
                maxLen = Math.max(maxLen, dp[i]);
            }
        }

        System.out.println("Longest valid parentheses length: " + maxLen);

        sc.close();
    }
}

// Time Complexity: O(n) - Single traversal of the string.
// Space Complexity: O(n) - DP array of size n.