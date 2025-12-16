package MasterList;

import java.util.Stack;

public class ValidParentheses {

    static boolean isValid(String str) {
        Stack<Character> stack = new Stack<>();

        char[] ch = str.toCharArray();

        for (char c : ch) {

            // If the current character is an opening bracket ((, {, [), push it onto the
            // stack.

            // If it’s a closing bracket (), }, ]):

            // Check if the stack is empty → that means there’s no matching opening bracket
            // → ❌ Invalid → return false.

            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);

                // Whenever an opening bracket appears, push it onto the stack.

                // Stack keeps track of the most recent unclosed bracket.

            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) {
                    return false;

                    // When a closing bracket appears:

                    // If the stack is empty → invalid (no opening bracket to match).

                    // Pop the top bracket (most recent opening one).

                }
                char top = stack.pop();
                // If the popped bracket doesn’t match the current closing bracket → invalid.
                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    return false; // mismatched pair

                }
            }

        }
        return stack.isEmpty();
        // After the loop, if the stack is empty → all brackets matched properly.

        // If not empty → some opening brackets didn’t have closing ones → invalid.
    }

    public static void main(String[] args) {
        String str = "{[()]}";

        if (isValid(str)) {
            System.out.println("Valid parentheses");
        } else {
            System.out.println("Invalid parentheses");
        }
    }
}
