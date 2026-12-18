/**
 * Single Number
 *
 * Problem: Every element appears twice except one; find the single one.
 *
 * Approach: XOR all elements: pairs cancel out (x ^ x = 0), leaving the unique value.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class SingleNumber {
    public static int singleNumber(int[] nums) {
        int result = 0;
        for (int n : nums) result ^= n;
        return result;
    }
    public static void main(String[] args) {
        System.out.println(singleNumber(new int[]{4,1,2,1,2})); // 4
    }
}
