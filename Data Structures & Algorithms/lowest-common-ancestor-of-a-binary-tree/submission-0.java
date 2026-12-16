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
    TreeNode res = null;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return traverse(root, p, q);
    }

    TreeNode traverse(TreeNode node, TreeNode p, TreeNode q) {
        if (node == null) return null;

        int nodeManagesCount = nodeManagesCount(node, p, q);
        if (nodeManagesCount == 2) {
            // store this as a potential answer and then look below.
            res = node;
        }
        traverse(node.left, p, q);
        traverse(node.right, p, q);
        return res;
    }

    int nodeManagesCount(TreeNode node, TreeNode p, TreeNode q) {
        if (node == null) return 0;
        
        int leftCount = nodeManagesCount(node.left, p, q);
        int rightCount = nodeManagesCount(node.right, p, q);
        int selfParent = (node.val == p.val || node.val == q.val) ? 1: 0;

        return leftCount + rightCount + selfParent;
    }
}