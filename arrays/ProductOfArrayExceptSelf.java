/**
 * Product of Array Except Self
 *
 * Problem: Return an array where each element is the product of all other elements, without using division.
 *
 * Approach: Multiply prefix products (left of i) with suffix products (right of i) in two passes.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1) extra (output excluded)
 */
import java.util.*;
public class ProductOfArrayExceptSelf {
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length; int[] out = new int[n];
        int prefix = 1;
        for (int i = 0; i < n; i++) { out[i] = prefix; prefix *= nums[i]; }
        int suffix = 1;
        for (int i = n-1; i >= 0; i--) { out[i] *= suffix; suffix *= nums[i]; }
        return out;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(productExceptSelf(new int[]{1,2,3,4}))); // [24, 12, 8, 6]
    }
}
