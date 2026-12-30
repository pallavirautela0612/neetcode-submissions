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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        // 1. Base Case (Null Handling):
        if (root == null || subRoot == null) {
            return root == subRoot;
        }

        // 2. Only return early if it's a TRUE match. If values match (root.val == subRoot.val) 
        // but structures don't (isSameTree is false), we MUST NOT return false here, we must 
        // let the code continue below to search deeper in case of duplicate node values.
        if ((root.val == subRoot.val) && isSameTree(root, subRoot)) {
            return true;
        }

        // 3. Search recursively & return {Java short-circuit: (skip right if found on the left)}
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean isSameTree(TreeNode p, TreeNode q) {

        if (p == null || q == null) return p == q;

        boolean isLeftSame = isSameTree(p.left, q.left);
        boolean isRightSame = isSameTree(p.right, q.right);

        return isLeftSame && isRightSame && (p.val == q.val);
    }
}
