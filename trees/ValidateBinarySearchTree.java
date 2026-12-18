/**
 * Validate Binary Search Tree
 *
 * Problem: Check whether a binary tree is a valid binary search tree.
 *
 * Approach: Every node must lie within a (low, high) bound inherited from its ancestors.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(h) stack
 */
public class ValidateBinarySearchTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val; this.left = left; this.right = right;
        }
    }

    public static boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    private static boolean validate(TreeNode node, long low, long high) {
        if (node == null) return true;
        if (node.val <= low || node.val >= high) return false;
        return validate(node.left, low, node.val) && validate(node.right, node.val, high);
    }
    public static void main(String[] args) {
        TreeNode good = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        TreeNode bad = new TreeNode(5, new TreeNode(1),
            new TreeNode(4, new TreeNode(3), new TreeNode(6)));
        System.out.println(isValidBST(good)); // true
        System.out.println(isValidBST(bad));  // false
    }
}
