/**
 * Merge Two Sorted Lists
 *
 * Problem: Merge two sorted linked lists into one sorted list.
 *
 * Approach: Use a dummy head and repeatedly attach the smaller of the two front nodes.
 *
 * Time Complexity:  O(n + m)
 * Space Complexity: O(1)
 */
public class MergeTwoSortedLists {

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

    public static ListNode mergeTwoLists(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (a != null && b != null) {
            if (a.val <= b.val) { tail.next = a; a = a.next; }
            else { tail.next = b; b = b.next; }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;
        return dummy.next;
    }
    public static void main(String[] args) {
        System.out.println(show(mergeTwoLists(build(1,2,4), build(1,3,4))));
    }
}
