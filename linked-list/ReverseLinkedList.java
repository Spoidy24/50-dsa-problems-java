/**
 * Reverse Linked List
 *
 * Problem: Reverse a singly linked list and return the new head.
 *
 * Approach: Walk the list once, flipping each next pointer to the previous node.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class ReverseLinkedList {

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

    public static ListNode reverseList(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev; prev = cur; cur = next;
        }
        return prev;
    }
    public static void main(String[] args) {
        System.out.println(show(reverseList(build(1,2,3,4,5)))); // 5 -> 4 -> 3 -> 2 -> 1
    }
}
