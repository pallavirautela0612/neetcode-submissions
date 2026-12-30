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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        // Base Case 1: Reached the end of a branch without finding p or q.
        if (root == null) return null;

        // Base Case 2: Found either p or q. Return this node up the call stack.
        if (p.equals(root) || q.equals(root)) return root;

        // Recursively search for p and q in the left and right subtrees.
        TreeNode leftAncestor = lowestCommonAncestor(root.left, p, q);
        TreeNode rightAncestor = lowestCommonAncestor(root.right, p, q);

        // Case 1: p & q were found in different subtrees making current 'root' as their LCA.
        if (leftAncestor != null && rightAncestor != null) return root;

        // Case 2: One/Both targets are in the left subtree.
        else if (leftAncestor != null) return leftAncestor;

        // Case 3: One/Both targets are in the right subtree,
        // OR neither was found (in which case rightAncestor is null).
        else return rightAncestor;
    }
}
