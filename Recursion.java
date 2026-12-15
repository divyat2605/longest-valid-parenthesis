// We use recursion to check whether the parentheses string is valid by tracking the current index and bracket count.
// For '*' characters, we try three possibilities: opening bracket, closing bracket, or an empty character.
import java.util.*;

public class Main {

    static boolean solve(String s, int ind, int cnt) {

        // If closing brackets exceed opening brackets
        if (cnt < 0) {
            return false;
        }

        // Base case
        if (ind == s.length()) {
            return cnt == 0;
        }

        // If opening bracket
        if (s.charAt(ind) == '(') {
            return solve(s, ind + 1, cnt + 1);
        }

        // If closing bracket
        if (s.charAt(ind) == ')') {
            return solve(s, ind + 1, cnt - 1);
        }

        // If '*', consider all three possibilities
        return solve(s, ind + 1, cnt + 1) ||
               solve(s, ind + 1, cnt - 1) ||
               solve(s, ind + 1, cnt);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string:");
        String s = sc.nextLine();

        System.out.println(solve(s, 0, 0));

        sc.close();
    }
}

// Time Complexity: O(3^n) - Each '*' can create three recursive calls.
// Space Complexity: O(n) - Recursive call stack.