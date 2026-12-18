/**
 * Climbing Stairs
 *
 * Problem: Count the distinct ways to climb n stairs taking 1 or 2 steps at a time.
 *
 * Approach: dp[i] = dp[i-1] + dp[i-2] (Fibonacci); keep only the last two values.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class ClimbingStairs {
    public static int climbStairs(int n) {
        if (n <= 2) return n;
        int prev2 = 1, prev1 = 2;
        for (int i = 3; i <= n; i++) {
            int cur = prev1 + prev2;
            prev2 = prev1; prev1 = cur;
        }
        return prev1;
    }
    public static void main(String[] args) {
        System.out.println(climbStairs(5));  // 8
        System.out.println(climbStairs(10)); // 89
    }
}
