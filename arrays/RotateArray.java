/**
 * Rotate Array
 *
 * Problem: Rotate an array to the right by k steps, in place.
 *
 * Approach: Reverse the whole array, then reverse the first k and the remaining n-k elements.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
import java.util.*;
public class RotateArray {
    public static void rotate(int[] nums, int k) {
        int n = nums.length; k %= n;
        reverse(nums, 0, n-1); reverse(nums, 0, k-1); reverse(nums, k, n-1);
    }
    private static void reverse(int[] a, int l, int r) {
        while (l < r) { int t=a[l]; a[l++]=a[r]; a[r--]=t; }
    }
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7}; rotate(a, 3);
        System.out.println(Arrays.toString(a)); // [5, 6, 7, 1, 2, 3, 4]
    }
}
