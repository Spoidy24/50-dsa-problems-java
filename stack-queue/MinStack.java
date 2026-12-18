/**
 * Min Stack
 *
 * Problem: Design a stack supporting push, pop, top and retrieving the minimum element, all in O(1).
 *
 * Approach: Keep a second stack that stores the minimum so far at each level.
 *
 * Time Complexity:  O(1) per operation
 * Space Complexity: O(n)
 */
import java.util.*;
public class MinStack {
    private final Deque<Integer> stack = new ArrayDeque<>();
    private final Deque<Integer> mins = new ArrayDeque<>();
    public void push(int val) {
        stack.push(val);
        mins.push(mins.isEmpty() ? val : Math.min(val, mins.peek()));
    }
    public void pop() { stack.pop(); mins.pop(); }
    public int top() { return stack.peek(); }
    public int getMin() { return mins.peek(); }
    public static void main(String[] args) {
        MinStack s = new MinStack();
        s.push(-2); s.push(0); s.push(-3);
        System.out.println(s.getMin()); // -3
        s.pop(); System.out.println(s.top() + " " + s.getMin()); // 0 -2
    }
}
