/**
 * Linked List Cycle
 *
 * Problem: Determine whether a linked list contains a cycle.
 *
 * Approach: Floyd's tortoise and hare: if a fast and slow pointer ever meet, there is a cycle.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class LinkedListCycle {

    static class ListNode {
        int val; ListNode next;
        ListNode(int val) { this.val = val; }
    }
    static ListNode build(int... values) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int v : values) { tail.next = new ListNode(v); tail = tail.next; }
        return dummy.next;
    }
    static String show(ListNode head) {
        StringBuilder sb = new StringBuilder();
        for (ListNode cur = head; cur != null; cur = cur.next)
            sb.append(cur.val).append(cur.next != null ? " -> " : "");
        return sb.toString();
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next; fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        ListNode head = build(3,2,0,-4);
        head.next.next.next.next = head.next; // create a cycle
        System.out.println(hasCycle(head));        // true
        System.out.println(hasCycle(build(1,2)));  // false
    }
}
