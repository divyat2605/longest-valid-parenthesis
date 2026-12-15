# Longest Valid Parentheses 

**Author:** Divya Tripathi  
**Language:** Java  
**Problem:** [Longest Valid Parentheses]

---

## Problem Statement

Given a string containing only `'('` and `')'`, return the length of the longest valid (well-formed) parentheses substring.

### Examples

| Input | Output | Explanation |
|---|---:|---|
| `(()` | `2` | The longest valid substring is `()` |
| `)()())` | `4` | The longest valid substring is `()()` |
| `""` | `0` | The string is empty |

### Constraints

- `0 <= s.length <= 3 * 10^4`
- `s[i]` is either `'('` or `')'`.

---

## Repository Files

The complete Java implementation for each approach is maintained in its own file. Select a file to view its full code:

| Approach | Java file |
|---|---|
| Recursion (Brute Force) | [`Recursion.java`](Recursion.java) |
| Stack | [`Stack.java`](Stack.java) |
| Dynamic Programming | [`DynamicProgramming.java`](DynamicProgramming.java) |
| Two Traversals | [`TwoTraversal.java`](TwoTraversal.java) |

> Run each file independently. If your IDE requires it, keep the public class name as `Main` or rename it to match the Java filename.

---

# Approach 1: Recursion (Brute Force)

### Intuition

Start a recursive exploration from every possible starting index. During each exploration, maintain a balance:

- Increase the balance for `'('`.
- Decrease the balance for `')'`.
- If the balance becomes negative, stop that exploration because there are more closing brackets than opening brackets.
- Whenever the balance becomes zero, the current substring is valid. Update the maximum length.

### Dry Run

Input: `(()`

| Substring checked | Balance | Result |
|---|---:|---|
| `(` | 1 | Not valid yet |
| `((` | 2 | Not valid yet |
| `(()` | 1 | Not valid |
| `()` (starting at index 1) | 0 | Valid; length = 2 |

Output:

```text
2
```

### Complexity

- **Time:** `O(n²)` — recursively explores substrings from each starting index.
- **Auxiliary Space:** `O(n)` — maximum recursion depth.

**Code:** [`Recursion.java`](Recursion.java)

---

# Approach 2: Stack

### Intuition

Use a stack to store indices of unmatched opening parentheses. Push `-1` initially as the base boundary. This boundary helps calculate the length of a valid substring.

### Working

1. Push `-1` onto the stack.
2. Traverse the string from left to right.
3. If the current character is `'('`, push its index.
4. If it is `')'`, pop the stack.
5. If the stack becomes empty, push the current index as the new invalid-substring boundary.
6. Otherwise, calculate the current valid length as `i - st.peek()` and update the maximum.

### Dry Run

Input: `)()())`

| Index | Character | Stack after processing | Maximum length |
|---:|:---:|---|---:|
| Initial | — | `[-1]` | 0 |
| 0 | `)` | `[0]` | 0 |
| 1 | `(` | `[0, 1]` | 0 |
| 2 | `)` | `[0]` | 2 |
| 3 | `(` | `[0, 3]` | 2 |
| 4 | `)` | `[0]` | 4 |
| 5 | `)` | `[5]` | 4 |

Output:

```text
4
```

### Complexity

- **Time:** `O(n)` — one traversal; each index is pushed and popped at most once.
- **Auxiliary Space:** `O(n)` — the stack can store up to `n` indices.

**Code:** [`Stack.java`](Stack.java)

---

# Approach 3: Dynamic Programming

### Intuition

Use a DP array where `dp[i]` stores the length of the longest valid parentheses substring that ends at index `i`.

Only a closing parenthesis `')'` can complete a valid substring, so we process those positions.

### Working

**Case 1: The previous character is `'('`**

A pair `()` is formed:

- If `i >= 2`, add the valid length ending two positions earlier.
- Otherwise, the current valid length is `2`.

```text
dp[i] = dp[i - 2] + 2
```

**Case 2: The previous character is `')'`**

Check the character immediately before the valid substring ending at `i - 1`. If that character is `'('`, it can match the current `')'`. Combine the new pair, the previous valid substring, and any valid substring preceding the matching `'('`.

```text
dp[i] = dp[i - 1] + dp[i - dp[i - 1] - 2] + 2
```

The implementation checks array boundaries before accessing the earlier DP value.

### Dry Run

Input: `(()())`

| Index | Character | `dp[i]` | Explanation |
|---:|:---:|---:|---|
| 0 | `(` | 0 | Opening bracket cannot end a valid pair |
| 1 | `(` | 0 | Opening bracket |
| 2 | `)` | 2 | Forms `()` |
| 3 | `(` | 0 | Opening bracket |
| 4 | `)` | 4 | Extends the valid substring |
| 5 | `)` | 6 | Combines the valid parts |

DP array:

```text
Index:  0  1  2  3  4  5
dp:     0  0  2  0  4  6
```

Output:

```text
6
```

### Complexity

- **Time:** `O(n)` — one traversal of the string.
- **Auxiliary Space:** `O(n)` — DP array of size `n`.

**Code:** [`DynamicProgramming.java`](DynamicProgramming.java)

---

# Approach 4: Two Traversals (Most Space-Efficient)

### Intuition

Use two counters, `open` and `close`, and traverse the string in both directions.

- **Left to Right:** Detects and resets when there are extra closing parentheses.
- **Right to Left:** Detects and resets when there are extra opening parentheses.

Whenever `open == close`, a valid substring has been found, with length `2 * open` (or equivalently `2 * close`).

### Working

**Left-to-right traversal**

1. Increment `open` for `'('` and `close` for `')'`.
2. If `open == close`, update the maximum length.
3. If `close > open`, reset both counters to zero.

**Right-to-left traversal**

1. Reset both counters.
2. Traverse from the last character to the first.
3. Count opening and closing parentheses.
4. If `open == close`, update the maximum length.
5. If `open > close`, reset both counters.

The reverse traversal is necessary to handle strings with extra opening parentheses that the first traversal cannot fully account for.

### Dry Run

Input: `)()())`

**Left to Right**

| Index | Character | Open | Close | Maximum length |
|---:|:---:|---:|---:|---:|
| 0 | `)` | 0 | 1 | 0 (reset) |
| 1 | `(` | 1 | 0 | 0 |
| 2 | `)` | 1 | 1 | 2 |
| 3 | `(` | 2 | 1 | 2 |
| 4 | `)` | 2 | 2 | 4 |
| 5 | `)` | 0 | 0 | 4 (reset) |

The right-to-left traversal checks for unmatched opening parentheses. The maximum remains `4`.

Output:

```text
4
```

### Complexity

- **Time:** `O(n)` — two linear traversals, which is still `O(n)`.
- **Auxiliary Space:** `O(1)` — only a constant number of variables are used.

**Code:** [`TwoTraversal.java`](TwoTraversal.java)

---

# Approach Comparison

| Approach | Time Complexity | Auxiliary Space |
|---|---:|---:|
| Recursion (Brute Force) | `O(n²)` | `O(n)` |
| Stack | `O(n)` | `O(n)` |
| Dynamic Programming | `O(n)` | `O(n)` |
| **Two Traversals** | **`O(n)`** | **`O(1)`** |

## Most Optimized Approach

**Two Traversals** is the most space-efficient approach among the four:

- Linear time complexity: `O(n)`.
- Constant auxiliary space: `O(1)`.
- No stack or DP array is required.
- The two directions handle both types of parenthesis imbalance.

## Key Takeaways

- **Recursion:** Explores substrings from each starting position; useful for understanding the brute-force idea.
- **Stack:** Tracks unmatched bracket indices and calculates valid lengths.
- **Dynamic Programming:** Stores the longest valid substring ending at every index.
- **Two Traversals:** Achieves linear time with constant auxiliary space.

---

**Author: Divya Tripathi**
