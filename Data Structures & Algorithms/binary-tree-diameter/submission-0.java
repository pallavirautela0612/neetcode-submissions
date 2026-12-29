/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    int diameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {

        dfs(root);
        return diameter;
    }

    private int dfs(TreeNode root) {

        if (root == null) return 0;

        int leftNodes = dfs(root.left);
        int rightNodes = dfs(root.right);

        /* 
        * Use Math.max to preserve the longest path found in any subtree. 
        * Without it, the final calculation at the root node will overwrite actual
        * larger diameters that don't pass through the root.
        */
        diameter = Math.max(diameter, (leftNodes + rightNodes));

        return Math.max(leftNodes, rightNodes) + 1;
    }
}
