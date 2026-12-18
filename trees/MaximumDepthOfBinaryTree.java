/**
 * Maximum Depth of Binary Tree
 *
 * Problem: Find the maximum depth (number of nodes on the longest root-to-leaf path) of a binary tree.
 *
 * Approach: Recursion: depth = 1 + max(depth of left, depth of right).
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(h) stack
 */
public class MaximumDepthOfBinaryTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val; this.left = left; this.right = right;
        }
    }

    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(3, new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(maxDepth(root)); // 3
    }
}
