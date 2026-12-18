/**
 * Invert Binary Tree
 *
 * Problem: Mirror a binary tree by swapping every node's left and right children.
 *
 * Approach: Recursively invert both subtrees, then swap them.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(h) stack
 */
public class InvertBinaryTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val; this.left = left; this.right = right;
        }
    }

    public static TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode tmp = root.left;
        root.left = invertTree(root.right);
        root.right = invertTree(tmp);
        return root;
    }
    static void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left); System.out.print(node.val + " "); inorder(node.right);
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4,
            new TreeNode(2, new TreeNode(1), new TreeNode(3)),
            new TreeNode(7, new TreeNode(6), new TreeNode(9)));
        inorder(invertTree(root)); System.out.println(); // 9 7 6 4 3 2 1
    }
}
