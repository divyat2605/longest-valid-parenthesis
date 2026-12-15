// We use two counters, open and close, to count opening and closing parentheses.
// We traverse left to right and right to left to find the longest valid substring.
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string:");
        String s = sc.nextLine();

        int maxLen = 0;

        // Left to Right Traversal
        int open = 0, close = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                open++;
            }
            else {
                close++;
            }

            if (open == close) {
                maxLen = Math.max(maxLen, 2 * close);
            }
            else if (close > open) {
                open = close = 0;
            }
        }

        // Right to Left Traversal
        open = close = 0;

        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) == '(') {
                open++;
            }
            else {
                close++;
            }

            if (open == close) {
                maxLen = Math.max(maxLen, 2 * open);
            }
            else if (open > close) {
                open = close = 0;
            }
        }

        System.out.println("Longest valid parentheses length: " + maxLen);

        sc.close();
    }
}

// Time Complexity: O(n) - Two traversals of the string.
// Space Complexity: O(1) - Only two counters and a few variables are used.