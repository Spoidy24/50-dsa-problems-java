/**
 * Implement Queue Using Stacks
 *
 * Problem: Implement a FIFO queue using only two LIFO stacks.
 *
 * Approach: Push onto an inbox stack; for pop/peek, pour inbox into outbox (reversing order) when outbox is empty.
 *
 * Time Complexity:  Amortised O(1) per operation
 * Space Complexity: O(n)
 */
import java.util.*;
public class QueueUsingStacks {
    private final Deque<Integer> inbox = new ArrayDeque<>();
    private final Deque<Integer> outbox = new ArrayDeque<>();
    public void push(int x) { inbox.push(x); }
    public int pop() { shift(); return outbox.pop(); }
    public int peek() { shift(); return outbox.peek(); }
    public boolean empty() { return inbox.isEmpty() && outbox.isEmpty(); }
    private void shift() {
        if (outbox.isEmpty())
            while (!inbox.isEmpty()) outbox.push(inbox.pop());
    }
    public static void main(String[] args) {
        QueueUsingStacks q = new QueueUsingStacks();
        q.push(1); q.push(2);
        System.out.println(q.peek()); // 1
        System.out.println(q.pop());  // 1
        System.out.println(q.empty()); // false
    }
}
