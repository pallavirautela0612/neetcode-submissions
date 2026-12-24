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
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subList = new ArrayList<>();

        if (root == null) return res; // if input os null tree

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while (!q.isEmpty()) {

            TreeNode node = q.poll();

            if (node == null) {

                // add sublist as one level is completed
                res.add(new ArrayList<>(subList));

                // if there are any childs (another level) present
                if (q.size() > 0) {

                    q.add(null);
                }
                
                subList.clear();
                continue;
            }

            subList.add(node.val);
            if (node.left != null) q.add(node.left);
            if (node.right != null) q.add(node.right);
        }

        return res;      
    }
}
