/**
 * Maximum Subarray (Kadane's Algorithm)
 *
 * Problem: Find the contiguous subarray with the largest sum and return that sum.
 *
 * Approach: Kadane: extend the current subarray or restart at the current element, whichever is larger.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class MaximumSubarray {
    public static int maxSubArray(int[] nums) {
        int current = nums[0], best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }
    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4})); // 6
    }
}
