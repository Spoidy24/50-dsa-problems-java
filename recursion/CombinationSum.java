/**
 * Combination Sum
 *
 * Problem: Find all combinations of candidates (reusable) that sum to a target.
 *
 * Approach: Backtracking with a start index to avoid duplicate combinations; prune when the remainder goes negative.
 *
 * Time Complexity:  O(2^t) roughly, t = target/min candidate
 * Space Complexity: O(t) stack
 */
import java.util.*;
public class CombinationSum {
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }
    private static void backtrack(int[] c, int remain, int start, List<Integer> cur, List<List<Integer>> res) {
        if (remain == 0) { res.add(new ArrayList<>(cur)); return; }
        if (remain < 0) return;
        for (int i = start; i < c.length; i++) {
            cur.add(c[i]);
            backtrack(c, remain - c[i], i, cur, res); // i, not i+1: reuse allowed
            cur.remove(cur.size() - 1);
        }
    }
    public static void main(String[] args) {
        System.out.println(combinationSum(new int[]{2,3,6,7}, 7)); // [[2,2,3],[7]]
    }
}
