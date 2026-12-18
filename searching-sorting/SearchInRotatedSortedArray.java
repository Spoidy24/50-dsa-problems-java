/**
 * Search in Rotated Sorted Array
 *
 * Problem: Search for a target in a sorted array that has been rotated at an unknown pivot.
 *
 * Approach: Modified binary search: one half is always sorted, so check whether the target lies in it.
 *
 * Time Complexity:  O(log n)
 * Space Complexity: O(1)
 */
public class SearchInRotatedSortedArray {
    public static int search(int[] nums, int target) {
        int l = 0, r = nums.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) return mid;
            if (nums[l] <= nums[mid]) {                 // left half sorted
                if (nums[l] <= target && target < nums[mid]) r = mid - 1; else l = mid + 1;
            } else {                                     // right half sorted
                if (nums[mid] < target && target <= nums[r]) l = mid + 1; else r = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println(search(new int[]{4,5,6,7,0,1,2}, 0)); // 4
    }
}
