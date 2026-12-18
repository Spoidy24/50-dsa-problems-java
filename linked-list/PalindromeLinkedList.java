/**
 * Palindrome Linked List
 *
 * Problem: Check whether a linked list reads the same forwards and backwards.
 *
 * Approach: Find the middle with fast/slow pointers, reverse the second half, compare both halves.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class PalindromeLinkedList {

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

    public static boolean isPalindrome(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        ListNode prev = null, cur = slow;
        while (cur != null) { ListNode nxt = cur.next; cur.next = prev; prev = cur; cur = nxt; }
        ListNode left = head, right = prev;
        while (right != null) {
            if (left.val != right.val) return false;
            left = left.next; right = right.next;
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(isPalindrome(build(1,2,2,1))); // true
        System.out.println(isPalindrome(build(1,2)));     // false
    }
}
