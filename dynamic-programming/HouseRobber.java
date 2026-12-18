/**
 * House Robber
 *
 * Problem: Rob houses with money amounts without robbing two adjacent houses; maximise the total.
 *
 * Approach: dp[i] = max(skip house i, rob it + dp[i-2]); keep only two rolling values.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class HouseRobber {
    public static int rob(int[] nums) {
        int prev2 = 0, prev1 = 0;
        for (int n : nums) {
            int cur = Math.max(prev1, prev2 + n);
            prev2 = prev1; prev1 = cur;
        }
        return prev1;
    }
    public static void main(String[] args) {
        System.out.println(rob(new int[]{2,7,9,3,1})); // 12 (2+9+1)
    }
}
