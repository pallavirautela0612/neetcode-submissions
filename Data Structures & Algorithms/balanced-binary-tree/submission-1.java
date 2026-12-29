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

    int maxDiff = 0;
    public boolean isBalanced(TreeNode root) {

        dfs(root);
        if (maxDiff <= 1) return true;
        
        return false;
    }

    private int dfs(TreeNode root) {

        if (root == null) return 0;

        int leftNodes = dfs(root.left);
        int rightNodes = dfs(root.right);

        maxDiff = Math.max(maxDiff, Math.abs(leftNodes - rightNodes));

        return Math.max(leftNodes, rightNodes) +1;
    }
}
