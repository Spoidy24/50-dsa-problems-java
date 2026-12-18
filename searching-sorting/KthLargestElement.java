/**
 * Kth Largest Element in an Array
 *
 * Problem: Find the kth largest element in an unsorted array.
 *
 * Approach: Keep a min-heap of size k; its top is always the kth largest seen so far.
 *
 * Time Complexity:  O(n log k)
 * Space Complexity: O(k)
 */
import java.util.*;
public class KthLargestElement {
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int n : nums) {
            heap.offer(n);
            if (heap.size() > k) heap.poll();
        }
        return heap.peek();
    }
    public static void main(String[] args) {
        System.out.println(findKthLargest(new int[]{3,2,1,5,6,4}, 2)); // 5
    }
}
