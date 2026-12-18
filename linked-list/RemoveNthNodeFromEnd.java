/**
 * Remove Nth Node From End of List
 *
 * Problem: Remove the nth node from the end of a linked list and return the head.
 *
 * Approach: Move a fast pointer n steps ahead, then advance both pointers together until fast reaches the end.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class RemoveNthNodeFromEnd {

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

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0); dummy.next = head;
        ListNode fast = dummy, slow = dummy;
        for (int i = 0; i <= n; i++) fast = fast.next;
        while (fast != null) { fast = fast.next; slow = slow.next; }
        slow.next = slow.next.next;
        return dummy.next;
    }
    public static void main(String[] args) {
        System.out.println(show(removeNthFromEnd(build(1,2,3,4,5), 2))); // 1 -> 2 -> 3 -> 5
    }
}
