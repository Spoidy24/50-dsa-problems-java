/**
 * Best Time to Buy and Sell Stock
 *
 * Problem: Given daily prices, find the maximum profit from one buy followed by one sell.
 *
 * Approach: Track the lowest price so far and the best profit achievable selling today.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class BestTimeToBuyAndSellStock {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE, best = 0;
        for (int p : prices) {
            minPrice = Math.min(minPrice, p);
            best = Math.max(best, p - minPrice);
        }
        return best;
    }
    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{7,1,5,3,6,4})); // 5
    }
}
