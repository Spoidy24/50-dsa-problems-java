/**
 * Container With Most Water
 *
 * Problem: Given heights of vertical lines, find two lines that with the x-axis hold the most water.
 *
 * Approach: Two pointers from both ends; always move the shorter line inward, since it limits the area.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class ContainerWithMostWater {
    public static int maxArea(int[] height) {
        int l = 0, r = height.length - 1, best = 0;
        while (l < r) {
            best = Math.max(best, Math.min(height[l], height[r]) * (r - l));
            if (height[l] < height[r]) l++; else r--;
        }
        return best;
    }
    public static void main(String[] args) {
        System.out.println(maxArea(new int[]{1,8,6,2,5,4,8,3,7})); // 49
    }
}
