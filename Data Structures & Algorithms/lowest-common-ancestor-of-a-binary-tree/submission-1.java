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
        Map<TreeNode, Integer> countsBelowNode = new HashMap<>();
        return traverse(root, p, q, countsBelowNode);
    }

    TreeNode traverse(TreeNode node, TreeNode p, TreeNode q, Map<TreeNode, Integer> countsBelowNode) {
        if (node == null) return null;

        int nodeManagesCount = nodeManagesCount(node, p, q, countsBelowNode);
        if (nodeManagesCount == 2) {
            // store this as a potential answer and then look below.
            res = node;
        }
        traverse(node.left, p, q, countsBelowNode);
        traverse(node.right, p, q, countsBelowNode);
        return res;
    }

    int nodeManagesCount(TreeNode node, TreeNode p, TreeNode q, Map<TreeNode, Integer> countsBelowNode) {
        if (node == null) return 0;
        if (countsBelowNode.containsKey(node)) return countsBelowNode.get(node);
        
        int leftCount = nodeManagesCount(node.left, p, q, countsBelowNode);
        int rightCount = nodeManagesCount(node.right, p, q, countsBelowNode);
        int selfParent = (node == p || node == q) ? 1: 0;

        int nodeCount = leftCount + rightCount + selfParent;
        countsBelowNode.put(node, nodeCount);
        return nodeCount;
    }
}