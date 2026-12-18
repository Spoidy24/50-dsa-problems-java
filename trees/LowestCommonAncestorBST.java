/**
 * Lowest Common Ancestor of a BST
 *
 * Problem: Find the lowest common ancestor of two nodes in a binary search tree.
 *
 * Approach: Walk down from the root: go left if both values are smaller, right if both are larger, else this node is the LCA.
 *
 * Time Complexity:  O(h)
 * Space Complexity: O(1)
 */
public class LowestCommonAncestorBST {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val; this.left = left; this.right = right;
        }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode cur = root;
        while (cur != null) {
            if (p.val < cur.val && q.val < cur.val) cur = cur.left;
            else if (p.val > cur.val && q.val > cur.val) cur = cur.right;
            else return cur;
        }
        return null;
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(6,
            new TreeNode(2, new TreeNode(0), new TreeNode(4)),
            new TreeNode(8, new TreeNode(7), new TreeNode(9)));
        System.out.println(lowestCommonAncestor(root, root.left, root.right).val); // 6
        System.out.println(lowestCommonAncestor(root, root.left, root.left.right).val); // 2
    }
}
