/**
 * Coin Change
 *
 * Problem: Find the fewest coins needed to make an amount, or -1 if impossible.
 *
 * Approach: dp[a] = 1 + min over coins of dp[a - coin]; build up from 0 to the amount.
 *
 * Time Complexity:  O(amount * coins)
 * Space Complexity: O(amount)
 */
import java.util.*;
public class CoinChange {
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int a = 1; a <= amount; a++)
            for (int coin : coins)
                if (coin <= a) dp[a] = Math.min(dp[a], dp[a - coin] + 1);
        return dp[amount] > amount ? -1 : dp[amount];
    }
    public static void main(String[] args) {
        System.out.println(coinChange(new int[]{1,2,5}, 11)); // 3 (5+5+1)
    }
}
