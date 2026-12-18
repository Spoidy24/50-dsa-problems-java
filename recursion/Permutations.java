/**
 * Permutations
 *
 * Problem: Return all permutations of a list of distinct integers.
 *
 * Approach: Backtracking with a used[] marker, building one position at a time.
 *
 * Time Complexity:  O(n * n!)
 * Space Complexity: O(n) stack
 */
import java.util.*;
public class Permutations {
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }
    private static void backtrack(int[] nums, boolean[] used, List<Integer> cur, List<List<Integer>> res) {
        if (cur.size() == nums.length) { res.add(new ArrayList<>(cur)); return; }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true; cur.add(nums[i]);
            backtrack(nums, used, cur, res);
            cur.remove(cur.size() - 1); used[i] = false;
        }
    }
    public static void main(String[] args) {
        System.out.println(permute(new int[]{1,2,3})); // 6 permutations
    }
}
