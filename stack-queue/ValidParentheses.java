/**
 * Valid Parentheses
 *
 * Problem: Check whether a string of brackets ()[]{} is correctly opened and closed.
 *
 * Approach: Push opening brackets on a stack; every closing bracket must match the top.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(n)
 */
import java.util.*;
public class ValidParentheses {
    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character,Character> match = Map.of(')', '(', ']', '[', '}', '{');
        for (char c : s.toCharArray()) {
            if (match.containsKey(c)) {
                if (stack.isEmpty() || stack.pop() != match.get(c)) return false;
            } else stack.push(c);
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {
        System.out.println(isValid("()[]{}")); // true
        System.out.println(isValid("(]"));     // false
    }
}
