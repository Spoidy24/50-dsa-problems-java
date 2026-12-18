/**
 * Move Zeroes
 *
 * Problem: Move all zeroes to the end of the array while keeping the order of non-zero elements, in place.
 *
 * Approach: Two pointers: write non-zero values to the front, then fill the rest with zeroes.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
import java.util.*;
public class MoveZeroes {
    public static void moveZeroes(int[] nums) {
        int write = 0;
        for (int n : nums) if (n != 0) nums[write++] = n;
        while (write < nums.length) nums[write++] = 0;
    }
    public static void main(String[] args) {
        int[] a = {0,1,0,3,12}; moveZeroes(a);
        System.out.println(Arrays.toString(a)); // [1, 3, 12, 0, 0]
    }
}
