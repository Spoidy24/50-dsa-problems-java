/**
 * Evaluate Reverse Polish Notation
 *
 * Problem: Evaluate an arithmetic expression written in Reverse Polish (postfix) notation.
 *
 * Approach: Push numbers; on an operator, pop two operands, apply it, push the result.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(n)
 */
import java.util.*;
public class EvaluateReversePolishNotation {
    public static int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String t : tokens) {
            switch (t) {
                case "+" -> stack.push(stack.pop() + stack.pop());
                case "*" -> stack.push(stack.pop() * stack.pop());
                case "-" -> { int b = stack.pop(), a = stack.pop(); stack.push(a - b); }
                case "/" -> { int b = stack.pop(), a = stack.pop(); stack.push(a / b); }
                default -> stack.push(Integer.parseInt(t));
            }
        }
        return stack.pop();
    }
    public static void main(String[] args) {
        System.out.println(evalRPN(new String[]{"2","1","+","3","*"})); // 9
    }
}
