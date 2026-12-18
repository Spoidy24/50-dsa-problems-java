/**
 * Longest Increasing Subsequence
 *
 * Problem: Find the length of the longest strictly increasing subsequence.
 *
 * Approach: Patience sorting: maintain the smallest possible tail for each subsequence length, using binary search.
 *
 * Time Complexity:  O(n log n)
 * Space Complexity: O(n)
 */
import java.util.*;
public class LongestIncreasingSubsequence {
    public static int lengthOfLIS(int[] nums) {
        List<Integer> tails = new ArrayList<>();
        for (int n : nums) {
            int i = Collections.binarySearch(tails, n);
            if (i < 0) i = -i - 1;
            if (i == tails.size()) tails.add(n); else tails.set(i, n);
        }
        return tails.size();
    }
    public static void main(String[] args) {
        System.out.println(lengthOfLIS(new int[]{10,9,2,5,3,7,101,18})); // 4
    }
}
