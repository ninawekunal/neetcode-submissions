/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Map<TreeNode, TreeNode> parentOf = new HashMap<>();
        traverse(root, parentOf);

        return lca(root, p, q, parentOf);
        
    }

    TreeNode lca (TreeNode root, TreeNode p, TreeNode q, Map<TreeNode, TreeNode> parentOf) {
        TreeNode a = p;
        TreeNode b = q;

        while (a != b) {
            if (a == root) a = q;
            else a = parentOf.get(a);
            if (b == root) b = p;
            else b = parentOf.get(b);
        }
        return a;
    }

    void traverse(TreeNode node, Map<TreeNode, TreeNode> parentOf) {
        if (node == null) return;

        if (node.left != null) parentOf.put(node.left, node);
        if (node.right != null) parentOf.put(node.right, node);
        traverse(node.left, parentOf);
        traverse(node.right, parentOf);
    }
}