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
    TreeNode lowest = null;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (p.val < q.val) lca(root, p, q);
        else lca(root, q, p);

        return this.lowest;
    }

    void lca (TreeNode node, TreeNode p, TreeNode q) {
        if (node == null || lowest != null) return;
        if (node == p || node == q) {
            this.lowest = node;
            return;
        }

        if (p.val < node.val && node.val < q.val) {
            this.lowest = node;
        }
        lca(node.left, p, q);
        lca(node.right, p, q);
    }
    
}
