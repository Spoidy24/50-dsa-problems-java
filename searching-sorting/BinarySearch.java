/**
 * Binary Search
 *
 * Problem: Find the index of a target in a sorted array, or -1 if absent.
 *
 * Approach: Halve the search range each step by comparing with the middle element.
 *
 * Time Complexity:  O(log n)
 * Space Complexity: O(1)
 */
public class BinarySearch {
    public static int search(int[] nums, int target) {
        int l = 0, r = nums.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) l = mid + 1; else r = mid - 1;
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println(search(new int[]{-1,0,3,5,9,12}, 9)); // 4
    }
}
