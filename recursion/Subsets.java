/**
 * Subsets (Power Set)
 *
 * Problem: Return all possible subsets of a set of distinct integers.
 *
 * Approach: Backtracking: at each index, choose to include or skip the element.
 *
 * Time Complexity:  O(n * 2^n)
 * Space Complexity: O(n) stack
 */
import java.util.*;
public class Subsets {
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }
    private static void backtrack(int[] nums, int i, List<Integer> cur, List<List<Integer>> res) {
        if (i == nums.length) { res.add(new ArrayList<>(cur)); return; }
        cur.add(nums[i]); backtrack(nums, i + 1, cur, res);   // include
        cur.remove(cur.size() - 1); backtrack(nums, i + 1, cur, res); // skip
    }
    public static void main(String[] args) {
        System.out.println(subsets(new int[]{1,2,3})); // 8 subsets
    }
}
