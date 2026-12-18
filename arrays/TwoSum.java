/**
 * Two Sum
 *
 * Problem: Given an array and a target, return indices of two numbers that add up to the target.
 *
 * Approach: Store each value's index in a hash map; for every element check if target - value was seen before.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(n)
 */
import java.util.*;
public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) return new int[]{seen.get(need), i};
            seen.put(nums[i], i);
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2,7,11,15}, 9))); // [0, 1]
    }
}
